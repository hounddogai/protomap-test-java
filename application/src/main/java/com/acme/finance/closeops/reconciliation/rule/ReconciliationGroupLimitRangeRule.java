package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationGroupLimitRangeRule(int min, int max) implements ReconciliationGroupRule {
    @Override
    public List<String> check(ReconciliationGroup item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
