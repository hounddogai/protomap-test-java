package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.List;

public record FallbackDriverBaselinePriorityRangeRule(int min, int max) implements FallbackDriverBaselineRule {
    @Override
    public List<String> check(FallbackDriverBaseline item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
