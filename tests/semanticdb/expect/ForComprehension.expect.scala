package example

class ForComprehension/*<-example::ForComprehension#*/ {
  for {
    a/*<-local2*/ <- List/*->scala::package.List.*/(1)
    b/*<-local0*//*->local0*/ <- List/*->scala::package.List.*/(1)
    if b/*->local0*/ >/*->scala::Int#`>`(+3).*/ 1
    c/*<-local3*//*->local3*/ = a/*->local2*/ +/*->scala::Int#`+`(+4).*/ b/*->local0*/
  } yield (a/*->local2*/, b/*->local0*/, c/*->local3*/)
  for {
    a/*<-local7*/ <- List/*->scala::package.List.*/(1)
    b/*<-local4*/ <- List/*->scala::package.List.*/(a/*->local7*/)
    if (
      a/*->local7*/,
      b/*->local4*/
    ) ==/*->scala::Any#`==`().*/ (1, 2)
    (
      c/*<-local8*/,
      d/*<-local9*/
    ) <- List/*->scala::package.List.*/((a/*->local7*/, b/*->local4*/))
    if (
      a/*->local7*/,
      b/*->local4*/,
      c/*->local8*/,
      d/*->local9*/
    ) ==/*->scala::Any#`==`().*/ (1, 2, 3, 4)
    e/*<-local10*//*->local10*/ = (
      a/*->local7*/,
      b/*->local4*/,
      c/*->local8*/,
      d/*->local9*/
    )
    if e/*->local10*/ ==/*->scala::Any#`==`().*/ (1, 2, 3, 4)
    f/*<-local6*/ <- List/*->scala::package.List.*/(e/*->local10*/)
  } yield {
    (
      a/*->local7*/,
      b/*->local4*/,
      c/*->local8*/,
      d/*->local9*/,
      e/*->local10*/,
      f/*->local6*/
    )
  }
  for x/*<-local11*/ <- List/*->scala::package.List.*/(1) yield x/*->local11*/ +/*->scala::Int#`+`(+4).*/ 1
  for x/*<-local12*/ <- List/*->scala::package.List.*/(1) do println/*->scala::Predef.println(+1).*/(x/*->local12*/)
  for x/*<-local14*/ <- List/*->scala::package.List.*/(1); y/*<-local13*/ <- List/*->scala::package.List.*/(x/*->local14*/) yield x/*->local14*/ +/*->scala::Int#`+`(+4).*/ y/*->local13*/
  for x/*<-local15*/ <- List/*->scala::package.List.*/(1) if x/*->local15*/ >/*->scala::Int#`>`(+3).*/ 0 yield x/*->local15*/ +/*->scala::Int#`+`(+4).*/ 1
  for x/*<-local16*//*->local16*/ <- List/*->scala::package.List.*/(1); y/*<-local19*//*->local19*/ = x/*->local16*/ +/*->scala::Int#`+`(+4).*/ 1; z/*<-local17*/ <- List/*->scala::package.List.*/(y/*->local19*/) yield z/*->local17*/
  for (a/*<-local21*/, b/*<-local22*/) <- List/*->scala::package.List.*/((1, 2)) yield a/*->local21*/ +/*->scala::Int#`+`(+4).*/ b/*->local22*/
  for case Some/*->scala::Some.*/(a/*<-local24*/) <- List/*->scala::package.List.*/(Option/*->scala::Option.*/(1)) yield a/*->local24*/
  for c/*<-local25*/ <- "ab" do println/*->scala::Predef.println(+1).*/(c/*->local25*/)
  for x/*<-local26*/ <- List/*->scala::package.List.*/(1) yield for y/*<-local27*/ <- List/*->scala::package.List.*/(x/*->local26*/) yield y/*->local27*/
  for x/*<-local28*/ <- List/*->scala::package.List.*/(1) yield x/*->local28*/
  for x/*<-local29*/ <- (Li/*->scala::collection::immutable::List#map().*/st/*->scala::package.List.*/(1)) yield x/*->local29*/
  for x/*<-local30*/ <- (fo/*->scala::collection::immutable::List#map().*/r y/*<-local31*/ <- List/*->scala::package.List.*/(1) yield y/*->local31*/) yield x/*->local30*/
  for x/*<-local32*//*->local32*/ <- List/*->scala::package.List.*/(1); y/*<-local34*//*->local34*/ = x/*->local32*/; if y/*->local34*/ >/*->scala::Int#`>`(+3).*/ 0 yield y/*->local34*/
  for x/*<-local35*/ <- Array/*->scala::Array.*/(1) yield x/*->local35*/
  for x/*<-local36*/ <- List/*->scala::package.List.*/(1).map/*->scala::collection::immutable::List#map().*/(i/*<-local37*/ => i/*->local37*/) yield x/*->local36*/
  for r/*<-local39*/ <- List/*->scala::package.List.*/(Array/*->scala::Array.*/(1)); x/*<-local38*/ <- r/*->local39*/ yield x/*->local38*/
  for p/*<-local40*/ <- List/*->scala::package.List.*/((1, 2)) yield p/*->local40*/ match { case (a/*<-local41*/, b/*<-local42*/) => a/*->local41*/ +/*->scala::Int#`+`(+4).*/ b/*->local42*/ }
  for case Some/*->scala::Some.*/(a/*<-local44*/) <- List/*->scala::package.List.*/(Option/*->scala::Option.*/(1)) if a/*->local44*/ >/*->scala::Int#`>`(+3).*/ 0 yield a/*->local44*/
  for x/*<-local45*//*->local45*/ <- Array/*->scala::Array.*/(1); y/*<-local47*//*->local47*/ = x/*->local45*/; if y/*->local47*/ >/*->scala::Int#`>`(+3).*/ 0 yield y/*->local47*/
  for x/*<-local48*//*->local48*/ <- List/*->scala::package.List.*/(1); y/*<-local52*//*->local52*/ = (for z/*<-local51*/ <- List/*->scala::package.List.*/(x/*->local48*/) yield z/*->local51*/); w/*<-local49*/ <- y/*->local52*/ yield w/*->local49*/

  def arrayView/*<-example::ForComprehension#arrayView().*/: Seq/*->scala::package.Seq#*/[Int/*->scala::Int#*/] = for x/*<-local53*/ <- Array/*->scala::Array.*/(1) yield x/*->local53*/

  def arrayBlock/*<-example::ForComprehension#arrayBlock().*/: Seq/*->scala::package.Seq#*/[Int/*->scala::Int#*/] =
    val y/*<-local54*/ = 1
    for x/*<-local55*/ <- Array/*->scala::Array.*/(y/*->local54*/) yield x/*->local55*/

  def checkWithImplicits/*<-example::ForComprehension#checkWithImplicits().*/(using scala.concurrent.ExecutionContext/*->scala::concurrent::ExecutionContext#*/) =
    for case Some/*->scala::Some.*/(a/*<-local57*/) <- scala.concurrent.Future/*->scala::concurrent::Future.*/(Option/*->scala::Option.*/(1)) yield a/*->local57*/

  def usingBlock/*<-example::ForComprehension#usingBlock().*/(using ForComprehension/*->example::ForComprehension.*/.Ctx/*->example::ForComprehension.Ctx#*/) =
    import ForComprehension/*->example::ForComprehension.*/.Box/*->example::ForComprehension.Box#*/
    val y/*<-local58*/ = 1
    for a/*<-local59*/ <- Box(y/*->local58*/) yield a/*->local59*/

  def unitFor/*<-example::ForComprehension#unitFor().*/(): Unit/*->scala::Unit#*/ =
    val y/*<-local60*/ = 1
    for x/*<-local61*/ <- List/*->scala::package.List.*/(y/*->local60*/) yield x/*->local61*/

  def refinedTypeArg/*<-example::ForComprehension#refinedTypeArg().*/ = for x/*<-local63*/ <- List/*->scala::package.List.*/(1) yield ForComprehension/*->example::ForComprehension.*/.mk/*->example::ForComprehension.mk().*/(x/*->local63*/)

  def refinedTypeArgParens/*<-example::ForComprehension#refinedTypeArgParens().*/ = for x/*<-local66*/ <- (Li/*->scala::collection::immutable::List#map().*/st/*->scala::package.List.*/(1)) yield ForComprehension/*->example::ForComprehension.*/.mk/*->example::ForComprehension.mk().*/(x/*->local66*/)

  def viewWithImplicits/*<-example::ForComprehension#viewWithImplicits().*/(using ForComprehension/*->example::ForComprehension.*/.Ctx/*->example::ForComprehension.Ctx#*/) =
    import ForComprehension/*->example::ForComprehension.*/.{Plain/*->example::ForComprehension.Plain#*/, toPlainOps/*->example::ForComprehension.toPlainOps().*/}
    for x/*<-local68*//*->local68*/ <- Plain(1); y/*<-local70*//*->local70*/ = x/*->local68*/; if y/*->local70*/ >/*->scala::Int#`>`(+3).*/ 0 yield y/*->local70*/

  def givenExtension/*<-example::ForComprehension#givenExtension().*/ =
    import ForComprehension/*->example::ForComprehension.*/.{G/*->example::ForComprehension.G#*/, given}
    for x/*<-local71*/ <- G(1)/*->example::ForComprehension.Functor#map().*/ yield x/*->local71*/

  def usingArgs/*<-example::ForComprehension#usingArgs().*/(using ForComprehension/*->example::ForComprehension.*/.Ctx/*->example::ForComprehension.Ctx#*/) =
    import ForComprehension/*->example::ForComprehension.*/.Box/*->example::ForComprehension.Box#*/
    for a/*<-local73*/ <- Box(1); b/*<-local72*/ <- Box(a/*->local73*/) yield a/*->local73*/ +/*->scala::Int#`+`(+4).*/ b/*->local72*/

  def extensions/*<-example::ForComprehension#extensions().*/ =
    import ForComprehension/*->example::ForComprehension.*/.{Opt/*->example::ForComprehension.Opt#*/, map/*->example::ForComprehension.map().*/, flatMap/*->example::ForComprehension.flatMap().*/}
    for a/*<-local75*/ <- Opt(1)/*->example::ForComprehension.flatMap().*/; b/*<-local74*/ <- Opt(a)/*->example::ForComprehension.map().*//*->local75*/ yield a/*->local75*/ +/*->scala::Int#`+`(+4).*/ b/*->local74*/
    for a/*<-local76*/ <- (Op/*->example::ForComprehension.map().*/t(1)) yield a/*->local76*/
    for a/*<-local77*/ <- (
 /*->example::ForComprehension.map().*/     Opt(1)
    ) yield a/*->local77*/

  def defaultArgument/*<-example::ForComprehension#defaultArgument().*/(using ForComprehension/*->example::ForComprehension.*/.Ctx/*->example::ForComprehension.Ctx#*/) = for x/*<-local78*/ <- ForComprehension/*->example::ForComprehension.*/.d/*->example::ForComprehension.d.*/ yield x/*->local78*/

  for case Some/*->scala::Some.*/(a/*<-local80*/) <- List/*->scala::package.List.*/(Option/*->scala::Option.*/(1)); b/*<-local81*//*->local81*/ = a/*->local80*/; if b/*->local81*/ >/*->scala::Int#`>`(+3).*/ 0 yield b/*->local81*/

  def liftedGenerator/*<-example::ForComprehension#liftedGenerator().*/(using ForComprehension/*->example::ForComprehension.*/.Ctx/*->example::ForComprehension.Ctx#*/) =
    import ForComprehension/*->example::ForComprehension.*/.E/*->example::ForComprehension.E.*//*->example::ForComprehension.E#*/
    for x/*<-local82*/ <- ForComprehension/*->example::ForComprehension.*/.D(1) yield x/*->local82*/
    for x/*<-local83*/ <- ForComprehension/*->example::ForComprehension.*/.D(1) if x/*->local83*/ >/*->scala::Int#`>`(+3).*/ 0 yield x/*->local83*/
    for a/*<-local85*/ <- ForComprehension/*->example::ForComprehension.*/.d/*->example::ForComprehension.d.*/; b/*<-local84*/ <- ForComprehension/*->example::ForComprehension.*/.D(a/*->local85*/) yield a/*->local85*/ +/*->scala::Int#`+`(+4).*/ b/*->local84*/
    for case Some/*->scala::Some.*/(a/*<-local87*/) <- ForComprehension/*->example::ForComprehension.*/.D(Option/*->scala::Option.*/(1)) yield a/*->local87*/
    for x/*<-local88*/ <- E(1)/*->example::ForComprehension.E.map().*/ yield x/*->local88*/

  def repeatedArgument/*<-example::ForComprehension#repeatedArgument().*/(using ForComprehension/*->example::ForComprehension.*/.Ctx/*->example::ForComprehension.Ctx#*/) = for x/*<-local89*/ <- ForComprehension/*->example::ForComprehension.*/.v/*->example::ForComprehension.v.*/ yield x/*->local89*/

  def liftedNested/*<-example::ForComprehension#liftedNested().*/(using ForComprehension/*->example::ForComprehension.*/.Ctx/*->example::ForComprehension.Ctx#*/) =
    for x/*<-local90*//*->local90*/ <- ForComprehension/*->example::ForComprehension.*/.D(1); y/*<-local92*//*->local92*/ = x/*->local90*/; if y/*->local92*/ >/*->scala::Int#`>`(+3).*/ 0 yield y/*->local92*/
    val y/*<-local93*/ = 1
    for x/*<-local94*/ <- ForComprehension/*->example::ForComprehension.*/.D(y/*->local93*/) yield x/*->local94*/

  def liftedUnit/*<-example::ForComprehension#liftedUnit().*/(using ForComprehension/*->example::ForComprehension.*/.Ctx/*->example::ForComprehension.Ctx#*/): Unit/*->scala::Unit#*/ = for x/*<-local95*/ <- ForComprehension/*->example::ForComprehension.*/.D(1) yield x/*->local95*/
}

object ForComprehension/*<-example::ForComprehension.*/ {
  class Ctx/*<-example::ForComprehension.Ctx#*/
  class Box/*<-example::ForComprehension.Box#*/[A/*<-example::ForComprehension.Box#[A]*/](val a/*<-example::ForComprehension.Box#a.*//*<-example::ForComprehension.Box#`<init>`().(a)*/: A/*->example::ForComprehension.Box#[A]*/) {
    def map/*<-example::ForComprehension.Box#map().*/[B/*<-example::ForComprehension.Box#map().[B]*/](f/*<-example::ForComprehension.Box#map().(f)*/: A/*->example::ForComprehension.Box#[A]*/ => B/*->example::ForComprehension.Box#map().[B]*/)(using Ctx/*->example::ForComprehension.Ctx#*/): Box/*->example::ForComprehension.Box#*/[B/*->example::ForComprehension.Box#map().[B]*/] = Box(f/*->example::ForComprehension.Box#map().(f)*/(a/*->example::ForComprehension.Box#a.*/))
    def flatMap/*<-example::ForComprehension.Box#flatMap().*/[B/*<-example::ForComprehension.Box#flatMap().[B]*/](f/*<-example::ForComprehension.Box#flatMap().(f)*/: A/*->example::ForComprehension.Box#[A]*/ => Box/*->example::ForComprehension.Box#*/[B/*->example::ForComprehension.Box#flatMap().[B]*/])(using Ctx/*->example::ForComprehension.Ctx#*/): Box/*->example::ForComprehension.Box#*/[B/*->example::ForComprehension.Box#flatMap().[B]*/] = f/*->example::ForComprehension.Box#flatMap().(f)*/(a/*->example::ForComprehension.Box#a.*/)
  }
  class Opt/*<-example::ForComprehension.Opt#*/[A/*<-example::ForComprehension.Opt#[A]*/](val a/*<-example::ForComprehension.Opt#a.*//*<-example::ForComprehension.Opt#`<init>`().(a)*/: A/*->example::ForComprehension.Opt#[A]*/)
  extension [A/*<-example::ForComprehension.map().[A]*//*<-example::ForComprehension.flatMap().[A]*//*<-example::ForComprehension.twice().[A]*/](o/*<-example::ForComprehension.map().(o)*//*<-example::ForComprehension.flatMap().(o)*//*<-example::ForComprehension.twice().(o)*/: Opt/*->example::ForComprehension.Opt#*/[A/*->example::ForComprehension.map().[A]*//*->example::ForComprehension.flatMap().[A]*//*->example::ForComprehension.twice().[A]*/]) {
    def map/*<-example::ForComprehension.map().*/[B/*<-example::ForComprehension.map().[B]*/](f/*<-example::ForComprehension.map().(f)*/: A/*->example::ForComprehension.map().[A]*/ => B/*->example::ForComprehension.map().[B]*/): Opt/*->example::ForComprehension.Opt#*/[B/*->example::ForComprehension.map().[B]*/] = Opt(f/*->example::ForComprehension.map().(f)*/(o/*->example::ForComprehension.map().(o)*/.a/*->example::ForComprehension.Opt#a.*/))
    def flatMap/*<-example::ForComprehension.flatMap().*/[B/*<-example::ForComprehension.flatMap().[B]*/](f/*<-example::ForComprehension.flatMap().(f)*/: A/*->example::ForComprehension.flatMap().[A]*/ => Opt/*->example::ForComprehension.Opt#*/[B/*->example::ForComprehension.flatMap().[B]*/]): Opt/*->example::ForComprehension.Opt#*/[B/*->example::ForComprehension.flatMap().[B]*/] = f/*->example::ForComprehension.flatMap().(f)*/(o/*->example::ForComprehension.flatMap().(o)*/.a/*->example::ForComprehension.Opt#a.*/)
    def twice/*<-example::ForComprehension.twice().*/: Opt/*->example::ForComprehension.Opt#*/[A/*->example::ForComprehension.twice().[A]*/] = map/*->example::ForComprehension.map().*/(x/*<-local96*/ => x/*->local96*/)
  }
  trait Foo/*<-example::ForComprehension.Foo#*/ { type T/*<-example::ForComprehension.Foo#T#*/ }
  def mk/*<-example::ForComprehension.mk().*/(i/*<-example::ForComprehension.mk().(i)*/: Int/*->scala::Int#*/): Foo/*->example::ForComprehension.Foo#*/ { type T/*<-local97*/ = Int/*->scala::Int#*/ } = ???/*->scala::Predef.`???`().*/
  class Plain/*<-example::ForComprehension.Plain#*/[A/*<-example::ForComprehension.Plain#[A]*/](val a/*<-example::ForComprehension.Plain#a.*//*<-example::ForComprehension.Plain#`<init>`().(a)*/: A/*->example::ForComprehension.Plain#[A]*/) {
    def map/*<-example::ForComprehension.Plain#map().*/[B/*<-example::ForComprehension.Plain#map().[B]*/](f/*<-example::ForComprehension.Plain#map().(f)*/: A/*->example::ForComprehension.Plain#[A]*/ => B/*->example::ForComprehension.Plain#map().[B]*/): Plain/*->example::ForComprehension.Plain#*/[B/*->example::ForComprehension.Plain#map().[B]*/] = Plain(f/*->example::ForComprehension.Plain#map().(f)*/(a/*->example::ForComprehension.Plain#a.*/))
  }
  class PlainOps/*<-example::ForComprehension.PlainOps#*/[A/*<-example::ForComprehension.PlainOps#[A]*/](p/*<-example::ForComprehension.PlainOps#p.*//*<-example::ForComprehension.PlainOps#`<init>`().(p)*/: Plain/*->example::ForComprehension.Plain#*/[A/*->example::ForComprehension.PlainOps#[A]*/]) {
    def withFilter/*<-example::ForComprehension.PlainOps#withFilter().*/(f/*<-example::ForComprehension.PlainOps#withFilter().(f)*/: A/*->example::ForComprehension.PlainOps#[A]*/ => Boolean/*->scala::Boolean#*/): Plain/*->example::ForComprehension.Plain#*/[A/*->example::ForComprehension.PlainOps#[A]*/] = p/*->example::ForComprehension.PlainOps#p.*/
  }
  import scala.language/*->scala::language.*/.implicitConversions/*->scala::language.implicitConversions.*/
  implicit def toPlainOps/*<-example::ForComprehension.toPlainOps().*/[A/*<-example::ForComprehension.toPlainOps().[A]*/](p/*<-example::ForComprehension.toPlainOps().(p)*/: Plain/*->example::ForComprehension.Plain#*/[A/*->example::ForComprehension.toPlainOps().[A]*/])(implicit c/*<-example::ForComprehension.toPlainOps().(c)*/: Ctx/*->example::ForComprehension.Ctx#*/): PlainOps/*->example::ForComprehension.PlainOps#*/[A/*->example::ForComprehension.toPlainOps().[A]*/] = PlainOps(p/*->example::ForComprehension.toPlainOps().(p)*/)
  class G/*<-example::ForComprehension.G#*/[A/*<-example::ForComprehension.G#[A]*/](val a/*<-example::ForComprehension.G#a.*//*<-example::ForComprehension.G#`<init>`().(a)*/: A/*->example::ForComprehension.G#[A]*/)
  trait Functor/*<-example::ForComprehension.Functor#*/[F/*<-example::ForComprehension.Functor#[F]*/[_]] {
    extension [A/*<-example::ForComprehension.Functor#map().[A]*/](fa/*<-example::ForComprehension.Functor#map().(fa)*/: F/*->example::ForComprehension.Functor#[F]*/[A/*->example::ForComprehension.Functor#map().[A]*/]) def map/*<-example::ForComprehension.Functor#map().*/[B/*<-example::ForComprehension.Functor#map().[B]*/](f/*<-example::ForComprehension.Functor#map().(f)*/: A/*->example::ForComprehension.Functor#map().[A]*/ => B/*->example::ForComprehension.Functor#map().[B]*/): F/*->example::ForComprehension.Functor#[F]*/[B/*->example::ForComprehension.Functor#map().[B]*/]
  }
  given Functor/*->example::ForComprehension.Functor#*/[G] = /*<-local103*/new Functor/*->example::ForComprehension.Functor#*/[G] {
    extension [A/*<-local98*/](fa/*<-local99*/: G/*->example::ForComprehension.G#*/[A/*->local98*/]) def map/*<-local102*/[B/*<-local100*/](f/*<-local101*/: A/*->local98*/ => B/*->local100*/): G/*->example::ForComprehension.G#*/[B/*->local100*/] = G(f/*->local101*/(fa/*->local99*/.a/*->example::ForComprehension.G#a.*/))
  }
  class D/*<-example::ForComprehension.D#*/[A/*<-example::ForComprehension.D#[A]*/](val a/*<-example::ForComprehension.D#a.*//*<-example::ForComprehension.D#`<init>`().(a)*/: A/*->example::ForComprehension.D#[A]*/) {
    def map/*<-example::ForComprehension.D#map().*/[B/*<-example::ForComprehension.D#map().[B]*//*<-example::ForComprehension.D#map$default$2().[B]*/](f/*<-example::ForComprehension.D#map().(f)*/: A/*->example::ForComprehension.D#[A]*/ => B/*->example::ForComprehension.D#map().[B]*/, n/*<-example::ForComprehension.D#map().(n)*/: Int/*->scala::Int#*/ = 0)(using Ctx/*->example::ForComprehension.Ctx#*/): D/*->example::ForComprehension.D#*/[B/*->example::ForComprehension.D#map().[B]*/] = D(f/*->example::ForComprehension.D#map().(f)*/(a/*->example::ForComprehension.D#a.*/))
    def flatMap/*<-example::ForComprehension.D#flatMap().*/[B/*<-example::ForComprehension.D#flatMap().[B]*//*<-example::ForComprehension.D#flatMap$default$2().[B]*/](f/*<-example::ForComprehension.D#flatMap().(f)*/: A/*->example::ForComprehension.D#[A]*/ => D/*->example::ForComprehension.D#*/[B/*->example::ForComprehension.D#flatMap().[B]*/], n/*<-example::ForComprehension.D#flatMap().(n)*/: Int/*->scala::Int#*/ = 0)(using Ctx/*->example::ForComprehension.Ctx#*/): D/*->example::ForComprehension.D#*/[B/*->example::ForComprehension.D#flatMap().[B]*/] = f/*->example::ForComprehension.D#flatMap().(f)*/(a/*->example::ForComprehension.D#a.*/)
    def withFilter/*<-example::ForComprehension.D#withFilter().*/(p/*<-example::ForComprehension.D#withFilter().(p)*/: A/*->example::ForComprehension.D#[A]*/ => Boolean/*->scala::Boolean#*/, n/*<-example::ForComprehension.D#withFilter().(n)*/: Int/*->scala::Int#*/ = 0): D/*->example::ForComprehension.D#*/[A/*->example::ForComprehension.D#[A]*/] = this
  }
  val d/*<-example::ForComprehension.d.*/: D/*->example::ForComprehension.D#*/[Int/*->scala::Int#*/] = D(1)
  class E/*<-example::ForComprehension.E#*/[A/*<-example::ForComprehension.E#[A]*/](val a/*<-example::ForComprehension.E#a.*//*<-example::ForComprehension.E#`<init>`().(a)*/: A/*->example::ForComprehension.E#[A]*/)
  object E/*<-example::ForComprehension.E.*/ {
    extension [A/*<-example::ForComprehension.E.map().[A]*//*<-example::ForComprehension.E.map$default$3().[A]*/](e/*<-example::ForComprehension.E.map().(e)*//*<-example::ForComprehension.E.map$default$3().(e)*/: E/*->example::ForComprehension.E#*/[A/*->example::ForComprehension.E.map().[A]*//*->example::ForComprehension.E.map$default$3().[A]*/]) def map/*<-example::ForComprehension.E.map().*/[B/*<-example::ForComprehension.E.map().[B]*//*<-example::ForComprehension.E.map$default$3().[B]*/](f/*<-example::ForComprehension.E.map().(f)*/: A/*->example::ForComprehension.E.map().[A]*/ => B/*->example::ForComprehension.E.map().[B]*/, n/*<-example::ForComprehension.E.map().(n)*/: Int/*->scala::Int#*/ = 0): E/*->example::ForComprehension.E#*/[B/*->example::ForComprehension.E.map().[B]*/] = E(f/*->example::ForComprehension.E.map().(f)*/(e/*->example::ForComprehension.E.map().(e)*/.a/*->example::ForComprehension.E#a.*/))
  }
  class V/*<-example::ForComprehension.V#*/[A/*<-example::ForComprehension.V#[A]*/](val a/*<-example::ForComprehension.V#a.*//*<-example::ForComprehension.V#`<init>`().(a)*/: A/*->example::ForComprehension.V#[A]*/) {
    def map/*<-example::ForComprehension.V#map().*/[B/*<-example::ForComprehension.V#map().[B]*/](f/*<-example::ForComprehension.V#map().(f)*/: A/*->example::ForComprehension.V#[A]*/ => B/*->example::ForComprehension.V#map().[B]*/, tags/*<-example::ForComprehension.V#map().(tags)*/: String/*->scala::Predef.String#*/*)(using Ctx/*->example::ForComprehension.Ctx#*/): V/*->example::ForComprehension.V#*/[B/*->example::ForComprehension.V#map().[B]*/] = V(f/*->example::ForComprehension.V#map().(f)*/(a/*->example::ForComprehension.V#a.*/))
  }
  val v/*<-example::ForComprehension.v.*/: V/*->example::ForComprehension.V#*/[Int/*->scala::Int#*/] = V(1)
}
