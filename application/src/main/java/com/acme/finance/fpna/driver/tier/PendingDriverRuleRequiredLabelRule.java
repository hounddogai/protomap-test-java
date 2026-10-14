package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record PendingDriverRuleRequiredLabelRule(String message) implements PendingDriverRuleRule {
    @Override
    public List<String> check(PendingDriverRule item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
