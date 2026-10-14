package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledFilingCheckpointCodePrefixRule(String prefix) implements ScheduledFilingCheckpointRule {
    @Override
    public List<String> check(ScheduledFilingCheckpoint item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
