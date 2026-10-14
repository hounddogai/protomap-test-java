package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record BatchedReconciliationCycleCodeLengthRule(int maxLength) implements BatchedReconciliationCycleRule {
    @Override
    public List<String> check(BatchedReconciliationCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
