package com.acme.finance.credit.rating.rule;

public record LenientRatingRuleMinimumOffsetAdjuster(double weight) implements LenientRatingRuleFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(LenientRatingRule item, double value) {
        return value + item.getMinimum() * weight;
    }
}
