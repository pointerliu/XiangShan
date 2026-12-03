package xiangshan.backend.vector.Decoder.DecodeFields.VecDecodeChannel

import chisel3.util.BitPat
import xiangshan.backend.decode.isa.Instructions.{VCPOP_M, VFIRST_M, VIOTA_M, VMSBF_M, VMSIF_M, VMSOF_M}
import xiangshan.backend.vector.Decoder.InstPattern.VecInstPattern
import xiangshan.backend.vector.Decoder.util.BoolDecodeField
import xiangshan.backend.vector.util.ScalaTypeExt.BooleanToExt
import xiangshan.macros.InstanceNameMacro.getVariableNameSeq

object MaskOpField extends BoolDecodeField[VecInstPattern] {
  override def name: String = "maskOp"

  override def genTable(op: VecInstPattern): BitPat = {
    usedNames.contains(op.name).toBitPat
  }

  val usedNames: Seq[String] = getVariableNameSeq(
    VCPOP_M, VFIRST_M,
    VMSBF_M, VMSIF_M, VMSOF_M,
    VIOTA_M,
  )
}
