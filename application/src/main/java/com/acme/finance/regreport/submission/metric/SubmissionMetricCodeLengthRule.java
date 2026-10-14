package com.acme.finance.regreport.submission.metric;

import java.util.ArrayList;
import java.util.List;

public record SubmissionMetricCodeLengthRule(int maxLength) implements SubmissionMetricRule {
    @Override
    public List<String> check(SubmissionMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
