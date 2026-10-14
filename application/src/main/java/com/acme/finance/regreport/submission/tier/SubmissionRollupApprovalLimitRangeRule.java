package com.acme.finance.regreport.submission.tier;

import java.util.ArrayList;
import java.util.List;

public record SubmissionRollupApprovalLimitRangeRule(double min, double max) implements SubmissionRollupRule {
    @Override
    public List<String> check(SubmissionRollup item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
