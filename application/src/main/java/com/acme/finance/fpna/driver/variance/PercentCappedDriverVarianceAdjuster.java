package com.acme.finance.fpna.driver.variance;

public record PercentCappedDriverVarianceAdjuster(double percent) implements CappedDriverVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedDriverVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
