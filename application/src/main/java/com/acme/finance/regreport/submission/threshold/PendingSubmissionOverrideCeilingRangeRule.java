package com.acme.finance.regreport.submission.threshold;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionOverrideCeilingRangeRule(
        double min,
        double max) implements PendingSubmissionOverrideRule {
    @Override
    public List<String> check(PendingSubmissionOverride item) {
        double value = item.getCeiling();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ceiling %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ceiling %s is above %s", value, max));
        }
        return problems;
    }
}
