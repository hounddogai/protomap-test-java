package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;

public record SubmissionBatchRequiredTitleRule(String message) implements SubmissionBatchRule {
    @Override
    public List<String> check(SubmissionBatch item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
