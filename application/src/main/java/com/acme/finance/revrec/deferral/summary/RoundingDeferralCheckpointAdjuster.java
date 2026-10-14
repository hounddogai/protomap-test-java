package com.acme.finance.revrec.deferral.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralCheckpointAdjuster(double step) implements DeferralCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
