package com.acme.finance.regreport.submission.milestone;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionMilestoneCodePrefixRule(String prefix) implements SubmissionMilestoneRule {
    @Override
    public List<String> check(SubmissionMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
