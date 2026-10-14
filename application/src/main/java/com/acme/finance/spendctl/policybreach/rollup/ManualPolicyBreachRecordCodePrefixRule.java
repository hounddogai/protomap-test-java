package com.acme.finance.spendctl.policybreach.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualPolicyBreachRecordCodePrefixRule(String prefix) implements ManualPolicyBreachRecordRule {
    @Override
    public List<String> check(ManualPolicyBreachRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
