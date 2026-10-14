package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveDeferralMappingAdjuster(double step) implements AdaptiveDeferralMappingFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveDeferralMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
