package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public record BatchedSpendLimitSlotCapacityRangeRule(int min, int max) implements BatchedSpendLimitSlotRule {
    @Override
    public List<String> check(BatchedSpendLimitSlot item) {
        int value = item.getCapacity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("capacity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("capacity %s is above %s", value, max));
        }
        return problems;
    }
}
