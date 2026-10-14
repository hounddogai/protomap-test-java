package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionBatchCodePrefixRule(String prefix) implements SubmissionBatchRule {
    @Override
    public List<String> check(SubmissionBatch item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
