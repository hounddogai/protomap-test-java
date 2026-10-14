package com.acme.finance.fpna.driver.cycle;

import java.util.ArrayList;
import java.util.List;

public record DriverCheckpointUpdatedAtRangeRule(int min, int max) implements DriverCheckpointRule {
    @Override
    public List<String> check(DriverCheckpoint item) {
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
