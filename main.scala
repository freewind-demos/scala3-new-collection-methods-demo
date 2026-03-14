// Scala 3 新集合方法示例
@main
def main(): Unit =
  val list = List(1, 2, 3, 4, 5)

  // iterate: 创建迭代序列
  val iter = List.iterate(0, 5)(_ + 1)
  println(s"iterate(0, 5): $iter")

  // unfold: 反向迭代 (Scala 2.13+)
  def unfoldExample[A, S](seed: S)(f: S => Option[(A, S)]): List[A] =
    f(seed) match
      case Some((a, s)) => a :: unfoldExample(s)(f)
      case None => Nil

  val unfolded = unfoldExample(0)(s => if s < 10 then Some((s, s + 1)) else None)
  println(s"unfold: $unfolded")

  // lazyList: 惰性列表
  val lazyNumbers = LazyList.from(1).take(5)
  println(s"LazyList: ${lazyNumbers.toList}")

  // 组合器
  val result = list
    .filter(_ > 2)
    .map(_ * 2)
    .take(2)
  println(s"组合: $result")

  // 管道操作符 (|>)
  // 需要扩展

  // 使用闭包简化
  val nums = List.range(1, 10)

  // partitionMap: 同时 partition 和 map
  val (lefts, rights) = nums.partitionMap(n =>
    if n % 2 == 0 then Right(n) else Left(n)
  )
  println(s"partitionMap - lefts: $lefts, rights: $rights")

  // collectSome: 只保留 Some
  val options = List(Some(1), None, Some(3), None, Some(5))
  val collected = options.collectSome
  println(s"collectSome: $collected")

  // distinctBy: 根据条件去重
  val withDup = List(1, 2, 3, 4, 5, 6)
  val distinct = withDup.distinctBy(_ % 2)
  println(s"distinctBy: $distinct")

  // slip: 按条件分割
  val (before, after) = nums.splitAtInclusive(_ > 3)
  println(s"splitAtInclusive - before: $before, after: $after")

// ==================== 扩展方法 ====================

extension [A](list: List[A])
  def splitAtInclusive(p: A => Boolean): (List[A], List[A]) =
    list.span(x => !p(x)) match
      case (before, Nil) => (before, Nil)
      case (before, rest) => (before, rest)
