package com.acme.finance.regreport.statutoryreturn.variance;

public record PercentPendingStatutoryReturnScoreAdjuster(
        double percent) implements PendingStatutoryReturnScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingStatutoryReturnScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
