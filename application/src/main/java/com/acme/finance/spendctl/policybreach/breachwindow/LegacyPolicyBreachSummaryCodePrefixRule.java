package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyPolicyBreachSummaryCodePrefixRule(String prefix) implements LegacyPolicyBreachSummaryRule {
    @Override
    public List<String> check(LegacyPolicyBreachSummary item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
