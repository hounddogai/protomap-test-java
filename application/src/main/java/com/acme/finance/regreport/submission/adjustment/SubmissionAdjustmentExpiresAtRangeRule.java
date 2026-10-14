package com.acme.finance.regreport.submission.adjustment;

import java.util.ArrayList;
import java.util.List;

public record SubmissionAdjustmentExpiresAtRangeRule(int min, int max) implements SubmissionAdjustmentRule {
    @Override
    public List<String> check(SubmissionAdjustment item) {
        int value = item.getExpiresAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("expires at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("expires at %s is above %s", value, max));
        }
        return problems;
    }
}
