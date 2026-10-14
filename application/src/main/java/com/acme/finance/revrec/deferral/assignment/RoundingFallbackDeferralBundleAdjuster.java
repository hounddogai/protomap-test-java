package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackDeferralBundleAdjuster(double step) implements FallbackDeferralBundleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackDeferralBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
