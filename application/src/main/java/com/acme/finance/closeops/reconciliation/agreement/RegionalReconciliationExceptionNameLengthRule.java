package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalReconciliationExceptionNameLengthRule(
        int maxLength) implements RegionalReconciliationExceptionRule {
    @Override
    public List<String> check(RegionalReconciliationException item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
