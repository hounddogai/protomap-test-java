package com.acme.finance.taxops.withholding.slot;

public record PercentWithholdingSlotAdjuster(double percent) implements WithholdingSlotStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
