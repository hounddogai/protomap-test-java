package com.acme.finance.credit.rating.rule;

public record CapLenientRatingRuleAdjuster(double cap) implements LenientRatingRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientRatingRule item, double value) {
        return Math.min(value, cap);
    }
}
