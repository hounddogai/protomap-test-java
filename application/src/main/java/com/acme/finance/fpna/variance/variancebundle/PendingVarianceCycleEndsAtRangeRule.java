package com.acme.finance.fpna.variance.variancebundle;

import java.util.ArrayList;
import java.util.List;

public record PendingVarianceCycleEndsAtRangeRule(int min, int max) implements PendingVarianceCycleRule {
    @Override
    public List<String> check(PendingVarianceCycle item) {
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
