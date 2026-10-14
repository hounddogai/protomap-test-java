package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record BatchedDriverCycleWindowDaysRangeRule(int min, int max) implements BatchedDriverCycleRule {
    @Override
    public List<String> check(BatchedDriverCycle item) {
        int value = item.getWindowDays();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("window days %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("window days %s is above %s", value, max));
        }
        return problems;
    }
}
