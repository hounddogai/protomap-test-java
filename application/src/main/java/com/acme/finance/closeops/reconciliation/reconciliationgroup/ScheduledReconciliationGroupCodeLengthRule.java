package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ScheduledReconciliationGroupCodeLengthRule(int maxLength) implements ScheduledReconciliationGroupRule {
    @Override
    public List<String> check(ScheduledReconciliationGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
