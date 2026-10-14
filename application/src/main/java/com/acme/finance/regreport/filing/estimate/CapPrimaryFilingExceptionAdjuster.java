package com.acme.finance.regreport.filing.estimate;

public record CapPrimaryFilingExceptionAdjuster(double cap) implements PrimaryFilingExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryFilingException item, double value) {
        return Math.min(value, cap);
    }
}
