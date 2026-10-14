package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedPolicyBreachRecordCodePrefixRule(String prefix) implements BatchedPolicyBreachRecordRule {
    @Override
    public List<String> check(BatchedPolicyBreachRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
