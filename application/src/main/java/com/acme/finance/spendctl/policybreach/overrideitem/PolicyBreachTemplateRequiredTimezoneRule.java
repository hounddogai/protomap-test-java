package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachTemplateRequiredTimezoneRule(String message) implements PolicyBreachTemplateRule {
    @Override
    public List<String> check(PolicyBreachTemplate item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
