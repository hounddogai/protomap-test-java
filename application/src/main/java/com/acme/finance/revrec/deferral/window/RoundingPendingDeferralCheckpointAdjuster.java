package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingDeferralCheckpointAdjuster(double step) implements PendingDeferralCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingDeferralCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
