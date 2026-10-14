package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralOverrideAdjuster(double step) implements DeferralOverrideStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
