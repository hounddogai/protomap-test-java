package com.acme.finance.taxops.withholding.baseline;

public record CapWithholdingBaselineAdjuster(double cap) implements WithholdingBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingBaseline item, double value) {
        return Math.min(value, cap);
    }
}
