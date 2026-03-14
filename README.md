# Scala3 新集合方法示例

## 简介

展示 Scala 3/Scala 2.13 中的新集合方法。

## 基本原理

Scala 集合库添加了许多新方法，使函数式操作更便捷。

## 启动和使用

```bash
scala-cli run .
```

## 教程

### iterate

```scala
List.iterate(0, 5)(_ + 1)  // List(0, 1, 2, 3, 4)
```

### partitionMap

```scala
val (lefts, rights) = nums.partitionMap(n =>
  if n % 2 == 0 then Right(n) else Left(n)
)
```

### collectSome

```scala
val collected = options.collectSome  // 过滤掉 None
```

### distinctBy

```scala
val distinct = list.distinctBy(_ % 2)  // 按条件去重
```

## 关键代码详解

```scala
val (lefts, rights) = nums.partitionMap(...)
```
同时进行 partition 和 map 操作，返回两个列表。
