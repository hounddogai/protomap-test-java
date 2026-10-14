package com.acme.finance.closeops.reconciliation.rollup;

import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationSnapshotTitleLengthRule(int maxLength) implements DefaultReconciliationSnapshotRule {
    @Override
    public List<String> check(DefaultReconciliationSnapshot item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
