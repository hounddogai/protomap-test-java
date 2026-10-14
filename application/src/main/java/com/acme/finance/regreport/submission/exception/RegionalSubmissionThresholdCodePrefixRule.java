package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RegionalSubmissionThresholdCodePrefixRule(String prefix) implements RegionalSubmissionThresholdRule {
    @Override
    public List<String> check(RegionalSubmissionThreshold item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
