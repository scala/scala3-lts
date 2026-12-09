// On 3.3, `apply(n: Int)` is a member of NonEmptyTuple rather than Tuple (unlike main)
trait SelectByName[Field <: String & Singleton, Rec <: NonEmptyTuple]:
  type Out
  extension (r: Rec) def apply[F <: Field]: Out // warn not crash
