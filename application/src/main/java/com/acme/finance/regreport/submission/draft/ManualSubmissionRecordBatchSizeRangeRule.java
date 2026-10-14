package com.acme.finance.regreport.submission.draft;

import java.util.ArrayList;
import java.util.List;

public record ManualSubmissionRecordBatchSizeRangeRule(int min, int max) implements ManualSubmissionRecordRule {
    @Override
    public List<String> check(ManualSubmissionRecord item) {
        int value = item.getBatchSize();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("batch size %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
