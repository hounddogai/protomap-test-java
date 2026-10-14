package com.acme.finance.regreport.filing.filingcheckpoint;

public record PercentScheduledFilingCheckpointAdjuster(double percent) implements ScheduledFilingCheckpointFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledFilingCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
