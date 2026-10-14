package com.acme.finance.credit.creditline.lineassignment;

public record CapAdaptiveCreditLineMappingAdjuster(double cap) implements AdaptiveCreditLineMappingModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveCreditLineMapping item, double value) {
        return Math.min(value, cap);
    }
}
