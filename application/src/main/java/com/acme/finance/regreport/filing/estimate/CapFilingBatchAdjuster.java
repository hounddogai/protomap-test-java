package com.acme.finance.regreport.filing.estimate;

public record CapFilingBatchAdjuster(double cap) implements FilingBatchStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingBatch item, double value) {
        return Math.min(value, cap);
    }
}
