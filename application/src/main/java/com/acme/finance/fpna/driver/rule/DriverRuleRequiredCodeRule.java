package com.acme.finance.fpna.driver.rule;

import java.util.ArrayList;
import java.util.List;

public record DriverRuleRequiredCodeRule(String message) implements DriverRuleRule {
    @Override
    public List<String> check(DriverRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
