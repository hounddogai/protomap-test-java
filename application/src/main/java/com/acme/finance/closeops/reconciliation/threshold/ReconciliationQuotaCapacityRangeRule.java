package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationQuotaCapacityRangeRule(int min, int max) implements ReconciliationQuotaRule {
    @Override
    public List<String> check(ReconciliationQuota item) {
        int value = item.getCapacity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("capacity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
