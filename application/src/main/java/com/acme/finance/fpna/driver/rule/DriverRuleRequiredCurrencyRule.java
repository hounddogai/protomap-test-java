package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record DriverRuleRequiredCurrencyRule(String message) implements DriverRuleRule {
    @Override
    public List<String> check(DriverRule item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
