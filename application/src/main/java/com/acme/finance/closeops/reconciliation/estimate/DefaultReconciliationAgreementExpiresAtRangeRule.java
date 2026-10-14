package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultReconciliationAgreementExpiresAtRangeRule(
        int min,
        int max) implements DefaultReconciliationAgreementRule {
    @Override
    public List<String> check(DefaultReconciliationAgreement item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
