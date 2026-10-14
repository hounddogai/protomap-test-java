package com.acme.finance.fpna.scenario.claim;

import java.util.ArrayList;
import java.util.List;

public record ScenarioClaimQuantityRangeRule(int min, int max) implements ScenarioClaimRule {
    @Override
    public List<String> check(ScenarioClaim item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
