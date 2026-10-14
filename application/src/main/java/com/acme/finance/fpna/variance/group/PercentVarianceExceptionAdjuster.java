package com.acme.finance.fpna.variance.group;

public record PercentVarianceExceptionAdjuster(double percent) implements VarianceExceptionFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
