package com.acme.finance.regreport.statutoryreturn.claim;

public record PercentScheduledStatutoryReturnRecordAdjuster(
        double percent) implements ScheduledStatutoryReturnRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledStatutoryReturnRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
