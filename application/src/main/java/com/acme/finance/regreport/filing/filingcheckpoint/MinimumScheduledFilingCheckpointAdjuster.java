package com.acme.finance.regreport.filing.filingcheckpoint;

public record MinimumScheduledFilingCheckpointAdjuster(double minimum) implements ScheduledFilingCheckpointFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledFilingCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
