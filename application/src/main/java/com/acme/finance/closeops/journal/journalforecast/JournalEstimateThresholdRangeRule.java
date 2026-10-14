package com.acme.finance.closeops.journal.journalforecast;

import java.util.ArrayList;
import java.util.List;

public record JournalEstimateThresholdRangeRule(double min, double max) implements JournalEstimateRule {
    @Override
    public List<String> check(JournalEstimate item) {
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
