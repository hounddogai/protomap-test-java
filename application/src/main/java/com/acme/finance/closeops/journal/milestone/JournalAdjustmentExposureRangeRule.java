package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public record JournalAdjustmentExposureRangeRule(double min, double max) implements JournalAdjustmentRule {
    @Override
    public List<String> check(JournalAdjustment item) {
        double value = item.getExposure();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("exposure %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("exposure %s is above %s", value, max));
        }
        return problems;
    }
}
