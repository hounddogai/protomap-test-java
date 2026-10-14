package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record RollingLimitBreachOverrideRequiredCodeRule(String message) implements RollingLimitBreachOverrideRule {
    @Override
    public List<String> check(RollingLimitBreachOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
