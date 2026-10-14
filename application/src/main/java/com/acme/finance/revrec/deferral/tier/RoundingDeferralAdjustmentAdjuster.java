package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralAdjustmentAdjuster(double step) implements DeferralAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
