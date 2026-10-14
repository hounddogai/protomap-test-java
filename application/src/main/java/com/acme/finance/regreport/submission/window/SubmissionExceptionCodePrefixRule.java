package com.acme.finance.regreport.submission.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SubmissionExceptionCodePrefixRule(String prefix) implements SubmissionExceptionRule {
    @Override
    public List<String> check(SubmissionException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
