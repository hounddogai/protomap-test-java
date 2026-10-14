package com.acme.finance.credit.rating.rule;

public record MinimumLenientRatingRuleAdjuster(double minimum) implements LenientRatingRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientRatingRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
