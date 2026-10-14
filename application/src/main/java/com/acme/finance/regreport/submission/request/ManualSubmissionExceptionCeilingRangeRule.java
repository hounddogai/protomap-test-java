package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record ManualSubmissionExceptionCeilingRangeRule(
        double min,
        double max) implements ManualSubmissionExceptionRule {
    @Override
    public List<String> check(ManualSubmissionException item) {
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
