package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackDeferralRollupAdjuster(double step) implements FallbackDeferralRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackDeferralRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
