package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationThresholdAttemptsRangeRule(int min, int max) implements CappedAllocationThresholdRule {
    @Override
    public List<String> check(CappedAllocationThreshold item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
