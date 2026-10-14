package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationBatchApprovalLimitRangeRule(double min, double max) implements ReconciliationBatchRule {
    @Override
    public List<String> check(ReconciliationBatch item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
