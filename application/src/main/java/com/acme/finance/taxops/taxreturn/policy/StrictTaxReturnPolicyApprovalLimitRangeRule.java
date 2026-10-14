package com.acme.finance.taxops.taxreturn.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictTaxReturnPolicyApprovalLimitRangeRule(double min, double max) implements StrictTaxReturnPolicyRule {
    @Override
    public List<String> check(StrictTaxReturnPolicy item) {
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
