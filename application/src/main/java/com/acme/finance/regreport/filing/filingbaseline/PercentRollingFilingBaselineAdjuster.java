package com.acme.finance.regreport.filing.filingbaseline;

public record PercentRollingFilingBaselineAdjuster(double percent) implements RollingFilingBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingFilingBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
