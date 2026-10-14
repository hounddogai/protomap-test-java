package com.acme.finance.taxops.filing.variance;

public record CapRollingFilingVarianceAdjuster(double cap) implements RollingFilingVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingFilingVariance item, double value) {
        return Math.min(value, cap);
    }
}
