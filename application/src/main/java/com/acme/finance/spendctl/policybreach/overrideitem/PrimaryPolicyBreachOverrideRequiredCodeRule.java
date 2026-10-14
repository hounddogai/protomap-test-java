package com.acme.finance.spendctl.policybreach.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record PrimaryPolicyBreachOverrideRequiredCodeRule(String message) implements PrimaryPolicyBreachOverrideRule {
    @Override
    public List<String> check(PrimaryPolicyBreachOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
