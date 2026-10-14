package com.acme.finance.taxops.withholding.withholdingreview;

public record CapWeightedWithholdingRequestAdjuster(double cap) implements WeightedWithholdingRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedWithholdingRequest item, double value) {
        return Math.min(value, cap);
    }
}
