package com.acme.finance.fpna.driver.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDriverSnapshotCeilingRangeRule(double min, double max) implements AdaptiveDriverSnapshotRule {
    @Override
    public List<String> check(AdaptiveDriverSnapshot item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
