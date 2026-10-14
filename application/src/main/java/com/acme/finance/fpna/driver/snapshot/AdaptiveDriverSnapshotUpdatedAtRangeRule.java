package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDriverSnapshotUpdatedAtRangeRule(int min, int max) implements AdaptiveDriverSnapshotRule {
    @Override
    public List<String> check(AdaptiveDriverSnapshot item) {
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
