package com.acme.finance.credit.limitbreach.breachgroup;

import java.util.ArrayList;
import java.util.List;

public record TieredLimitBreachGroupRequiredLabelRule(String message) implements TieredLimitBreachGroupRule {
    @Override
    public List<String> check(TieredLimitBreachGroup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
