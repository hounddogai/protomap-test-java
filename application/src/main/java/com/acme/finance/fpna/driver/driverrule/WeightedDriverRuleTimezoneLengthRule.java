package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;

public record WeightedDriverRuleTimezoneLengthRule(int maxLength) implements WeightedDriverRuleRule {
    @Override
    public List<String> check(WeightedDriverRule item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
