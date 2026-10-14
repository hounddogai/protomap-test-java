package com.acme.finance.regreport.filing.filingbaseline;

public record CapRollingFilingBaselineAdjuster(double cap) implements RollingFilingBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingFilingBaseline item, double value) {
        return Math.min(value, cap);
    }
}
