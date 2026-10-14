package com.acme.finance.regreport.filing.filingbaseline;

public record CapCappedFilingBatchAdjuster(double cap) implements CappedFilingBatchModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedFilingBatch item, double value) {
        return Math.min(value, cap);
    }
}
