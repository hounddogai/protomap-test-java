package com.acme.finance.revrec.deferral.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralMappingAdjuster(double step) implements DeferralMappingFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
