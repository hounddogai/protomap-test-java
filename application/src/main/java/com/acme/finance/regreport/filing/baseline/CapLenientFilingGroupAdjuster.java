package com.acme.finance.regreport.filing.baseline;

public record CapLenientFilingGroupAdjuster(double cap) implements LenientFilingGroupAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientFilingGroup item, double value) {
        return Math.min(value, cap);
    }
}
