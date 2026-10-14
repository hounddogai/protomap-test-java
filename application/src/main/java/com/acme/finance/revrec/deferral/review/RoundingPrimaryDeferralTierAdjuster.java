package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryDeferralTierAdjuster(double step) implements PrimaryDeferralTierStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryDeferralTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
