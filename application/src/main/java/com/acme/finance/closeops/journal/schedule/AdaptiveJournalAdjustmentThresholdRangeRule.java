package com.acme.finance.closeops.journal.schedule;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveJournalAdjustmentThresholdRangeRule(
        double min,
        double max) implements AdaptiveJournalAdjustmentRule {
    @Override
    public List<String> check(AdaptiveJournalAdjustment item) {
        double value = item.getThreshold();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("threshold %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("threshold %s is above %s", value, max));
        }
        return problems;
    }
}
