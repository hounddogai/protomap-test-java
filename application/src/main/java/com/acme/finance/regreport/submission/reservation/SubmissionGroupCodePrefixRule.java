package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionGroupCodePrefixRule(String prefix) implements SubmissionGroupRule {
    @Override
    public List<String> check(SubmissionGroup item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
