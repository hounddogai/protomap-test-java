package com.acme.finance.spendctl.policybreach.baseline;

import java.util.ArrayList;
import java.util.List;

public record FallbackPolicyBreachRecordVersionRangeRule(int min, int max) implements FallbackPolicyBreachRecordRule {
    @Override
    public List<String> check(FallbackPolicyBreachRecord item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
