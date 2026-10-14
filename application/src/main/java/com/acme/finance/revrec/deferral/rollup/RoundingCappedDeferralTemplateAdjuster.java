package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedDeferralTemplateAdjuster(double step) implements CappedDeferralTemplateStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedDeferralTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
