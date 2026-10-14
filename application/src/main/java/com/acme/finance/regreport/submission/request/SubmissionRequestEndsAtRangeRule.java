package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record SubmissionRequestEndsAtRangeRule(int min, int max) implements SubmissionRequestRule {
    @Override
    public List<String> check(SubmissionRequest item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
