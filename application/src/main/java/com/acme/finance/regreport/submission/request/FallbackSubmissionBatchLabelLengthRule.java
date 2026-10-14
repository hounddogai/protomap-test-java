package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record FallbackSubmissionBatchLabelLengthRule(int maxLength) implements FallbackSubmissionBatchRule {
    @Override
    public List<String> check(FallbackSubmissionBatch item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
