package com.acme.finance.taxops.withholding.milestone;

public record PercentStrictWithholdingSlotAdjuster(double percent) implements StrictWithholdingSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictWithholdingSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
