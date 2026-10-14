package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverRuleRequiredCodeRule(String message) implements PendingDriverRuleRule {
    @Override
    public List<String> check(PendingDriverRule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
