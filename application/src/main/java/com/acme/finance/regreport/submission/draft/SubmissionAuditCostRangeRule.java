package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAuditCostRangeRule(double min, double max) implements SubmissionAuditRule {
    @Override
    public List<String> check(SubmissionAudit item) {
        double value = item.getCost();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("cost %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("cost %s is above %s", value, max));
        }
        return problems;
    }
}
