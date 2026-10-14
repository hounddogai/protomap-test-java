package com.acme.finance.regreport.filing.estimate;

public record CapFilingRecordAdjuster(double cap) implements FilingRecordAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingRecord item, double value) {
        return Math.min(value, cap);
    }
}
