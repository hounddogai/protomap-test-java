package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredDeferralRollupAdjuster(double step) implements TieredDeferralRollupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredDeferralRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
