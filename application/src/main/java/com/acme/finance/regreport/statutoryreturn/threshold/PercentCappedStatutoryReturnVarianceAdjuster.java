package com.acme.finance.regreport.statutoryreturn.threshold;

public record PercentCappedStatutoryReturnVarianceAdjuster(
        double percent) implements CappedStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedStatutoryReturnVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
