package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;

public record SubmissionBatchBatchSizeRangeRule(int min, int max) implements SubmissionBatchRule {
    @Override
    public List<String> check(SubmissionBatch item) {
        int value = item.getBatchSize();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("batch size %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("batch size %s is above %s", value, max));
        }
        return problems;
    }
}
