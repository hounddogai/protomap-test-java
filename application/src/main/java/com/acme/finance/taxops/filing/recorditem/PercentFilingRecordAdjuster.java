package com.acme.finance.taxops.filing.recorditem;

public record PercentFilingRecordAdjuster(double percent) implements FilingRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
