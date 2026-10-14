package com.acme.finance.taxops.nexus.digest;

import java.util.ArrayList;
import java.util.List;

public record NexusEstimateVersionRangeRule(int min, int max) implements NexusEstimateRule {
    @Override
    public List<String> check(NexusEstimate item) {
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
