package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationSnapshotCodeLengthRule(int maxLength) implements DefaultReconciliationSnapshotRule {
    @Override
    public List<String> check(DefaultReconciliationSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
