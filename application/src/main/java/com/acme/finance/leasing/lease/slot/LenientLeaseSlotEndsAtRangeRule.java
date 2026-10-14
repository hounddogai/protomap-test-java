package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public record LenientLeaseSlotEndsAtRangeRule(int min, int max) implements LenientLeaseSlotRule {
    @Override
    public List<String> check(LenientLeaseSlot item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
