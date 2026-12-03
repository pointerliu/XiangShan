package xiangshan.backend.vector.Decoder.DecodeFields.SimpleDecodeChannel

import chisel3.util.BitPat
import xiangshan.backend.vector.Decoder.InstPattern.InstPattern
import xiangshan.backend.vector.Decoder.util.BoolDecodeField
import xiangshan.backend.vector.util.ScalaTypeExt.BooleanToExt
import xiangshan.macros.InstanceNameMacro.getVariableNameSeq

object FlushPipeField extends BoolDecodeField[InstPattern] {
  import xiangshan.backend.decode.isa.Instructions._

  override def name: String = "flushPipe"

  override def genTable(op: InstPattern): BitPat = {
    insts.contains(op.name).toBitPat
  }

  // FENCE and PAUSE only order memory/execution; they set noSpec/blockBack and
  // drain the store buffer in Fence.scala, so they must not flush the pipeline.
  val insts = getVariableNameSeq(
    SFENCE_VMA,
    FENCE_I,
    SFENCE_INVAL_IR,
    HFENCE_GVMA,
    HFENCE_VVMA,
  )
}
