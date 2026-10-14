package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledFilingCheckpointAdjuster(double step) implements ScheduledFilingCheckpointFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledFilingCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
