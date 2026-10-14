package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationRuleApprovalLimitRangeRule(
        double min,
        double max) implements LenientReconciliationRuleRule {
    @Override
    public List<String> check(LenientReconciliationRule item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
