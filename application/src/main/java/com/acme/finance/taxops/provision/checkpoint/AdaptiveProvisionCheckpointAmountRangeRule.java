package com.acme.finance.taxops.provision.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveProvisionCheckpointAmountRangeRule(
        double min,
        double max) implements AdaptiveProvisionCheckpointRule {
    @Override
    public List<String> check(AdaptiveProvisionCheckpoint item) {
        double value = item.getAmount();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("amount %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("amount %s is above %s", value, max));
        }
        return problems;
    }
}
