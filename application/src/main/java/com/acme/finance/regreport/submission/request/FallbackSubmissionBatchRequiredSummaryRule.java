package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record FallbackSubmissionBatchRequiredSummaryRule(String message) implements FallbackSubmissionBatchRule {
    @Override
    public List<String> check(FallbackSubmissionBatch item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
