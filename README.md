# ZhouBianYou 周边游平台

基于 Spring Boot + Vue 2 的综合性周边游服务平台

[Demo 地址]() | [项目文档]()

## 🎯 项目介绍

一款面向旅游行业的综合性周边游服务平台，提供景点浏览、房间预订、旅游团管理等核心功能。通过集成百度AI能力，实现智能客服与内容分析，提升用户体验。

## 🛠 技术栈

### 后端
- Spring Boot 2.2
- MyBatis Plus 2.3
- Shiro 1.3.2 (权限管理)
- MySQL 5.7+
- 百度 AI SDK

### 前端
- Vue 2.6
- Element UI 2.13
- ECharts 4.6
- Vue Router 3.1
- Axios

## 📦 核心功能

- 🏞 **景点管理** - 景点信息浏览、在线预订、用户评论
- 🏨 **房间预订** - 酒店房间查询、预订、入住管理
- 👥 **旅游团** - 旅游线路发布、团队管理、报名缴费
- 💬 **智能客服** - 基于百度AI的智能问答系统
- 📊 **数据看板** - ECharts可视化数据统计
- 🔐 **权限管理** - Shiro角色权限控制

## 🚀 快速启动

### 环境要求

- JDK 1.8+
- MySQL 5.7+
- Node.js 12+
- Maven 3.6+

### 1. 数据库配置

```sql
CREATE DATABASE zhoubianyoupingtai DEFAULT CHARACTER SET utf8mb4;
```

修改 `src/main/resources/application.yml` 中的数据库配置：
```yaml
spring:
  datasource:
    url: jdbc:mysql://127.0.0.1:3306/zhoubianyoupingtai?useUnicode=true&characterEncoding=utf-8
    username: root
    password: your_password
```

### 2. 后端启动

```bash
cd zhoubianyoupingtai
mvn spring-boot:run
```

### 3. 前端启动

```bash
cd src/main/resources/admin/admin
npm install
npm run serve
```

## 📂 项目结构

```
zhoubianyoupingtai/
├── src/main/java/com/
│   ├── annotation/        # 自定义注解
│   ├── config/             # 配置类
│   ├── controller/         # 控制器层
│   ├── dao/                # 数据访问层
│   ├── entity/             # 实体类
│   ├── service/            # 业务逻辑层
│   ├── thread/             # 多线程处理
│   └── utils/              # 工具类
├── src/main/resources/
│   ├── admin/admin/        # 管理后台前端
│   ├── front/              # 用户前台页面
│   └── application.yml     # 配置文件
└── db.sql                  # 数据库脚本
```

## 🔑 主要特性

- **分层架构** - Controller-Service-Dao 三层设计，职责分离
- **权限控制** - 基于 Shiro 的 RBAC 权限管理模型
- **AI 集成** - 百度AI SDK 实现智能问答
- **数据可视化** - ECharts 图表统计
- **RESTful API** - 统一接口规范

## 📝 License

MIT License
