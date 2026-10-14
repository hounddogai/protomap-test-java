package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationSnapshotCapacityRangeRule(int min, int max) implements AllocationSnapshotRule {
    @Override
    public List<String> check(AllocationSnapshot item) {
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
