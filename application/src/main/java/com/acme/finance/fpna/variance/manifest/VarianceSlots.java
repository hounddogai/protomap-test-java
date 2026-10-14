package com.acme.finance.fpna.variance.manifest;

public final class VarianceSlots {
    private VarianceSlots() {}

    /** Starts a variance slot in status planned. */
    public static VarianceSlot newVarianceSlot(String code, String name) {
        return new VarianceSlot(code, name, false, "", "", 0, 0, VarianceSlotStatus.PLANNED);
    }
}
