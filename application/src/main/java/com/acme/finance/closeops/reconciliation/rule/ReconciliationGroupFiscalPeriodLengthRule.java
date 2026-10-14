package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationGroupFiscalPeriodLengthRule(int maxLength) implements ReconciliationGroupRule {
    @Override
    public List<String> check(ReconciliationGroup item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
