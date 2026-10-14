package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledFilingProfileCodePrefixRule(String prefix) implements ScheduledFilingProfileRule {
    @Override
    public List<String> check(ScheduledFilingProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
