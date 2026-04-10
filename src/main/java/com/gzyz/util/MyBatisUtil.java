package com.gzyz.util;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import java.io.IOException;
import java.io.InputStream;

public class MyBatisUtil {
    // 1. 定义SqlSessionFactory（单例，全局只创建一次）
    private static SqlSessionFactory sqlSessionFactory;

    // 2. 静态代码块：类加载时初始化SqlSessionFactory
    static {
        try {
            // 加载MyBatis核心配置文件（mybatis-config.xml）
            String resource = "mybatis-config.xml";
            InputStream inputStream = Resources.getResourceAsStream(resource);
            // 构建SqlSessionFactory
            sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        } catch (IOException e) {
            e.printStackTrace();
            // 初始化失败直接抛出异常，避免后续空指针
            throw new RuntimeException("MyBatis初始化失败！", e);
        }
    }

    // 3. 获取SqlSession的方法（自动提交事务设为false，需要手动commit）
    public static SqlSession getSqlSession() {
        return sqlSessionFactory.openSession(false);
    }

    // 可选：重载方法，支持自动提交事务
    public static SqlSession getSqlSession(boolean autoCommit) {
        return sqlSessionFactory.openSession(autoCommit);
    }
}