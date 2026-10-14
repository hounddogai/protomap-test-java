package com.acme.finance.taxops.filing.request;

public record CapFilingRequestAdjuster(double cap) implements FilingRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingRequest item, double value) {
        return Math.min(value, cap);
    }
}
