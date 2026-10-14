package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachClaimGraceDaysRangeRule(int min, int max) implements CappedPolicyBreachClaimRule {
    @Override
    public List<String> check(CappedPolicyBreachClaim item) {
        int value = item.getGraceDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("grace days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("grace days %s is above %s", value, max));
        }
        return problems;
    }
}
