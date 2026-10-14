package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public record LenientRatingRuleMinimumRangeRule(double min, double max) implements LenientRatingRuleRule {
    @Override
    public List<String> check(LenientRatingRule item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
