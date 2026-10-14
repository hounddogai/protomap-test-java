package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record ManualSubmissionRecordExpiresAtRangeRule(int min, int max) implements ManualSubmissionRecordRule {
    @Override
    public List<String> check(ManualSubmissionRecord item) {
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
