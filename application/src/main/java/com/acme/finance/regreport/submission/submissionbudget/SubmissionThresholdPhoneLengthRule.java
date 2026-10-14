package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;

public record SubmissionThresholdPhoneLengthRule(int maxLength) implements SubmissionThresholdRule {
    @Override
    public List<String> check(SubmissionThreshold item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
