package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalDeferralBatchAdjuster(double step) implements GlobalDeferralBatchAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalDeferralBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
