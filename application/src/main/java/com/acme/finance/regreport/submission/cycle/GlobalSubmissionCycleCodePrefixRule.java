package com.acme.finance.regreport.submission.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalSubmissionCycleCodePrefixRule(String prefix) implements GlobalSubmissionCycleRule {
    @Override
    public List<String> check(GlobalSubmissionCycle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
