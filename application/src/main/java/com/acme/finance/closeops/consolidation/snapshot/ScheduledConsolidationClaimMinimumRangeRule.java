package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationClaimMinimumRangeRule(
        double min,
        double max) implements ScheduledConsolidationClaimRule {
    @Override
    public List<String> check(ScheduledConsolidationClaim item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
