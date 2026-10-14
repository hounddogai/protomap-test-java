package com.acme.finance.regreport.submission.submissionmetric;

import java.util.ArrayList;
import java.util.List;

public record PendingSubmissionMetricCodeLengthRule(int maxLength) implements PendingSubmissionMetricRule {
    @Override
    public List<String> check(PendingSubmissionMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
