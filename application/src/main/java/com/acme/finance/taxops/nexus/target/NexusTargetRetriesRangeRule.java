package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public record NexusTargetRetriesRangeRule(int min, int max) implements NexusTargetRule {
    @Override
    public List<String> check(NexusTarget item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
