package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralPreferenceAdjuster(double step) implements DeferralPreferenceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
