package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;

public record ScenarioAllocationWindowDaysRangeRule(int min, int max) implements ScenarioAllocationRule {
    @Override
    public List<String> check(ScenarioAllocation item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
