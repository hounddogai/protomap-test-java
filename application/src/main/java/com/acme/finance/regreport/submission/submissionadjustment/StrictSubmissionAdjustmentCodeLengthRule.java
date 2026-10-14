package com.acme.finance.regreport.submission.submissionadjustment;

import java.util.ArrayList;
import java.util.List;

public record StrictSubmissionAdjustmentCodeLengthRule(int maxLength) implements StrictSubmissionAdjustmentRule {
    @Override
    public List<String> check(StrictSubmissionAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
