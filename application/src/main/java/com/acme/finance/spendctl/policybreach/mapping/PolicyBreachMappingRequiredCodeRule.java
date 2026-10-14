package com.acme.finance.spendctl.policybreach.mapping;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachMappingRequiredCodeRule(String message) implements PolicyBreachMappingRule {
    @Override
    public List<String> check(PolicyBreachMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
