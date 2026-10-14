package com.acme.finance.regreport.submission.allocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionCycleCodePrefixRule(String prefix) implements SubmissionCycleRule {
    @Override
    public List<String> check(SubmissionCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
