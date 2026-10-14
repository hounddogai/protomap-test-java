package com.acme.finance.credit.covenant.allocation;

public record PercentLenientCovenantVarianceAdjuster(double percent) implements LenientCovenantVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientCovenantVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
