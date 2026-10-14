package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackSubmissionBatchCodePrefixRule(String prefix) implements FallbackSubmissionBatchRule {
    @Override
    public List<String> check(FallbackSubmissionBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
