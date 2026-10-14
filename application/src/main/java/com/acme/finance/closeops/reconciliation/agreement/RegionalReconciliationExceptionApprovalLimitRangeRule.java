package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalReconciliationExceptionApprovalLimitRangeRule(
        double min,
        double max) implements RegionalReconciliationExceptionRule {
    @Override
    public List<String> check(RegionalReconciliationException item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
