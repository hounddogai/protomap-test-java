package com.acme.finance.spendctl.policybreach.draft;

import java.util.ArrayList;
import java.util.List;

public record ManualPolicyBreachOverrideCreatedAtRangeRule(int min, int max) implements ManualPolicyBreachOverrideRule {
    @Override
    public List<String> check(ManualPolicyBreachOverride item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
