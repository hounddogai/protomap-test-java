package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;

public record StrictSubmissionAdjustmentRequiredCodeRule(String message) implements StrictSubmissionAdjustmentRule {
    @Override
    public List<String> check(StrictSubmissionAdjustment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
