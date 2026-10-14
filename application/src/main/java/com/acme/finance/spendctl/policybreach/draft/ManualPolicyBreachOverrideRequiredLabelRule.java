package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record ManualPolicyBreachOverrideRequiredLabelRule(String message) implements ManualPolicyBreachOverrideRule {
    @Override
    public List<String> check(ManualPolicyBreachOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
