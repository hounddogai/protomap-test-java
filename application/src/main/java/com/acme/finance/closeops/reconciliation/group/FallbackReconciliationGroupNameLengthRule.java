package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationGroupNameLengthRule(int maxLength) implements FallbackReconciliationGroupRule {
    @Override
    public List<String> check(FallbackReconciliationGroup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
