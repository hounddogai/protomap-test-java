package com.acme.finance.credit.covenant.target;

public record PercentCovenantVarianceAdjuster(double percent) implements CovenantVarianceFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
