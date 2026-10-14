package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualPolicyBreachOverrideCodePrefixRule(String prefix) implements ManualPolicyBreachOverrideRule {
    @Override
    public List<String> check(ManualPolicyBreachOverride item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
