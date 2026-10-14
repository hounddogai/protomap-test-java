package com.acme.finance.credit.rating.window;

public record CapAdaptiveRatingRuleAdjuster(double cap) implements AdaptiveRatingRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveRatingRule item, double value) {
        return Math.min(value, cap);
    }
}
