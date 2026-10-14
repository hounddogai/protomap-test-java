package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;

public record WeightedDriverRuleCreatedAtRangeRule(int min, int max) implements WeightedDriverRuleRule {
    @Override
    public List<String> check(WeightedDriverRule item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
