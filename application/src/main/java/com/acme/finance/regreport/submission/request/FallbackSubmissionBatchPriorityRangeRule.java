package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record FallbackSubmissionBatchPriorityRangeRule(int min, int max) implements FallbackSubmissionBatchRule {
    @Override
    public List<String> check(FallbackSubmissionBatch item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
