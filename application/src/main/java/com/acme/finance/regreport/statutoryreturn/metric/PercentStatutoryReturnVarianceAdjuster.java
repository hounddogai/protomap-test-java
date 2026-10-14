package com.acme.finance.regreport.statutoryreturn.metric;

public record PercentStatutoryReturnVarianceAdjuster(double percent) implements StatutoryReturnVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
