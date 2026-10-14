package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.ArrayList;
import java.util.List;

public record TieredLimitBreachGroupThresholdRangeRule(double min, double max) implements TieredLimitBreachGroupRule {
    @Override
    public List<String> check(TieredLimitBreachGroup item) {
        double value = item.getThreshold();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("threshold %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
