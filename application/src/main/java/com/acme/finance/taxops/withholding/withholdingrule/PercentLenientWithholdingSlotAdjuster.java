package com.acme.finance.taxops.withholding.withholdingrule;

public record PercentLenientWithholdingSlotAdjuster(double percent) implements LenientWithholdingSlotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientWithholdingSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
