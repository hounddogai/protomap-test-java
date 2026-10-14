package com.acme.finance.investor.allocation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationSnapshotRevisionRangeRule(int min, int max) implements LegacyAllocationSnapshotRule {
    @Override
    public List<String> check(LegacyAllocationSnapshot item) {
        int value = item.getRevision();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("revision %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("revision %s is above %s", value, max));
        }
        return problems;
    }
}
