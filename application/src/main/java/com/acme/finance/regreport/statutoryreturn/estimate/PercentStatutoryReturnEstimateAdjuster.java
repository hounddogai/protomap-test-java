package com.acme.finance.regreport.statutoryreturn.estimate;

public record PercentStatutoryReturnEstimateAdjuster(double percent) implements StatutoryReturnEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
