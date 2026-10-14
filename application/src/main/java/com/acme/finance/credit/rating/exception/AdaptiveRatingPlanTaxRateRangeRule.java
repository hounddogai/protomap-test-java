package com.acme.finance.credit.rating.exception;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingPlanTaxRateRangeRule(double min, double max) implements AdaptiveRatingPlanRule {
    @Override
    public List<String> check(AdaptiveRatingPlan item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
