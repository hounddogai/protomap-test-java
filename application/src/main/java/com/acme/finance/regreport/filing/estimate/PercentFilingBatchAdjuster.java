package com.acme.finance.regreport.filing.estimate;

public record PercentFilingBatchAdjuster(double percent) implements FilingBatchStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
