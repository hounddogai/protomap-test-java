package com.acme.finance.credit.creditline.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackCreditLineProfileAdjuster(double step) implements FallbackCreditLineProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackCreditLineProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
