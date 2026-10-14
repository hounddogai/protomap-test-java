package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;

public record WeightedDriverRuleRequiredNameRule(String message) implements WeightedDriverRuleRule {
    @Override
    public List<String> check(WeightedDriverRule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
