package com.acme.finance.taxops.withholding.profile;

public record CapWithholdingRollupAdjuster(double cap) implements WithholdingRollupFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingRollup item, double value) {
        return Math.min(value, cap);
    }
}
