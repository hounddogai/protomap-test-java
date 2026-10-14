package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSummaryMinimumRangeRule(double min, double max) implements SubmissionSummaryRule {
    @Override
    public List<String> check(SubmissionSummary item) {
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
