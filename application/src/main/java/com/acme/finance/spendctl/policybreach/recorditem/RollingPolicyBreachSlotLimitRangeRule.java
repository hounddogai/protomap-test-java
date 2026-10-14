package com.acme.finance.spendctl.policybreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RollingPolicyBreachSlotLimitRangeRule(int min, int max) implements RollingPolicyBreachSlotRule {
    @Override
    public List<String> check(RollingPolicyBreachSlot item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
