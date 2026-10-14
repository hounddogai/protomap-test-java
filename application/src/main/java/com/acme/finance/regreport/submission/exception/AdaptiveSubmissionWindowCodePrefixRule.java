package com.acme.finance.regreport.submission.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveSubmissionWindowCodePrefixRule(String prefix) implements AdaptiveSubmissionWindowRule {
    @Override
    public List<String> check(AdaptiveSubmissionWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
