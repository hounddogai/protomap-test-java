package com.acme.finance.closeops.elimination.rule;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveEliminationCheckpointRateRangeRule(
        double min,
        double max) implements AdaptiveEliminationCheckpointRule {
    @Override
    public List<String> check(AdaptiveEliminationCheckpoint item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
