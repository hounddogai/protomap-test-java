package com.acme.finance.regreport.submission.summary;

import java.util.ArrayList;
import java.util.List;

public record DefaultSubmissionRollupStartsAtRangeRule(int min, int max) implements DefaultSubmissionRollupRule {
    @Override
    public List<String> check(DefaultSubmissionRollup item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
