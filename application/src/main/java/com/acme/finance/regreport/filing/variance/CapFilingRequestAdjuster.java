package com.acme.finance.regreport.filing.variance;

public record CapFilingRequestAdjuster(double cap) implements FilingRequestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingRequest item, double value) {
        return Math.min(value, cap);
    }
}
