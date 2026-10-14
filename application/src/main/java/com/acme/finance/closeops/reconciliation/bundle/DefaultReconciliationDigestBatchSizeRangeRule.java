package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationDigestBatchSizeRangeRule(
        int min,
        int max) implements DefaultReconciliationDigestRule {
    @Override
    public List<String> check(DefaultReconciliationDigest item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
