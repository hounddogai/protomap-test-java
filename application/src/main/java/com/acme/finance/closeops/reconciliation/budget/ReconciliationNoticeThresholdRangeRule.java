package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationNoticeThresholdRangeRule(double min, double max) implements ReconciliationNoticeRule {
    @Override
    public List<String> check(ReconciliationNotice item) {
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
