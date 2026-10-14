package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public record BatchedReconciliationSnapshotCodeLengthRule(int maxLength) implements BatchedReconciliationSnapshotRule {
    @Override
    public List<String> check(BatchedReconciliationSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
