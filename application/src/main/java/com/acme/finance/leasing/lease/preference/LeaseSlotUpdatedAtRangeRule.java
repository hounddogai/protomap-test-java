package com.acme.finance.leasing.lease.preference;

import java.util.ArrayList;
import java.util.List;

public record LeaseSlotUpdatedAtRangeRule(int min, int max) implements LeaseSlotRule {
    @Override
    public List<String> check(LeaseSlot item) {
        int value = item.getUpdatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("updated at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("updated at %s is above %s", value, max));
        }
        return problems;
    }
}
