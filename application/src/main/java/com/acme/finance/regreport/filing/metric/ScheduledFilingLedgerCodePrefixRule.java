package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledFilingLedgerCodePrefixRule(String prefix) implements ScheduledFilingLedgerRule {
    @Override
    public List<String> check(ScheduledFilingLedger item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
