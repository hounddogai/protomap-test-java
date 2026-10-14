package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;

public record TieredAmortizationClaimApprovalLimitRangeRule(
        double min,
        double max) implements TieredAmortizationClaimRule {
    @Override
    public List<String> check(TieredAmortizationClaim item) {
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
