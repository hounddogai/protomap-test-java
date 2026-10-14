package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;

public record WeightedDriverRuleFloorValueRangeRule(double min, double max) implements WeightedDriverRuleRule {
    @Override
    public List<String> check(WeightedDriverRule item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
