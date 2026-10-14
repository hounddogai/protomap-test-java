package com.acme.finance.taxops.filing.filingentry;

public record PercentFilingSlotAdjuster(double percent) implements FilingSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
