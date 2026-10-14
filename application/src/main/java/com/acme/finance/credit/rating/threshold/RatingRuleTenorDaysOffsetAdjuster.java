package com.acme.finance.credit.rating.threshold;

public record RatingRuleTenorDaysOffsetAdjuster(double weight) implements RatingRuleAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(RatingRule item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
