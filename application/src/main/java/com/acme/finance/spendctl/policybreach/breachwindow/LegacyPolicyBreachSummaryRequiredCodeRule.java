package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;

public record LegacyPolicyBreachSummaryRequiredCodeRule(String message) implements LegacyPolicyBreachSummaryRule {
    @Override
    public List<String> check(LegacyPolicyBreachSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
