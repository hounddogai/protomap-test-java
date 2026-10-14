package com.acme.finance.regreport.statutoryreturn.cycle;

import java.util.ArrayList;
import java.util.List;

public record WeightedStatutoryReturnCycleVersionRangeRule(
        int min,
        int max) implements WeightedStatutoryReturnCycleRule {
    @Override
    public List<String> check(WeightedStatutoryReturnCycle item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
