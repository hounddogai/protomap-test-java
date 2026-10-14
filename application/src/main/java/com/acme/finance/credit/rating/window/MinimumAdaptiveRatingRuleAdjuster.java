package com.acme.finance.credit.rating.window;

public record MinimumAdaptiveRatingRuleAdjuster(double minimum) implements AdaptiveRatingRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveRatingRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
