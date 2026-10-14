package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCovenantBaselineMinimumRangeRule(double min, double max) implements AdaptiveCovenantBaselineRule {
    @Override
    public List<String> check(AdaptiveCovenantBaseline item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
