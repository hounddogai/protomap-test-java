package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientRatingRuleAdjuster(double step) implements LenientRatingRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientRatingRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
