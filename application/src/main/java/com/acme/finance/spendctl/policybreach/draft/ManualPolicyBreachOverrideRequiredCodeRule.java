package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record ManualPolicyBreachOverrideRequiredCodeRule(String message) implements ManualPolicyBreachOverrideRule {
    @Override
    public List<String> check(ManualPolicyBreachOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
