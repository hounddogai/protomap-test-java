package com.acme.finance.spendctl.policybreach.window;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachRequestRequiredGlAccountRule(String message) implements PolicyBreachRequestRule {
    @Override
    public List<String> check(PolicyBreachRequest item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
