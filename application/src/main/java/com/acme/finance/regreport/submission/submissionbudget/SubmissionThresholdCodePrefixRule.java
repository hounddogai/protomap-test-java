package com.acme.finance.regreport.submission.submissionbudget;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionThresholdCodePrefixRule(String prefix) implements SubmissionThresholdRule {
    @Override
    public List<String> check(SubmissionThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
