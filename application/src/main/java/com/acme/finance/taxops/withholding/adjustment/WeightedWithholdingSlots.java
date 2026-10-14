package com.acme.finance.taxops.withholding.adjustment;

public final class WeightedWithholdingSlots {
    private WeightedWithholdingSlots() {}

    /** Starts a weighted withholding slot in status open. */
    public static WeightedWithholdingSlot newWeightedWithholdingSlot(String code, String title) {
        return new WeightedWithholdingSlot(code, title, "", false, 0, "", WeightedWithholdingSlotStatus.OPEN);
    }
}
