package com.acme.finance.regreport.filing.tier;

public record CapStrictFilingRequestAdjuster(double cap) implements StrictFilingRequestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictFilingRequest item, double value) {
        return Math.min(value, cap);
    }
}
