package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public record FilingEntryRequiredTimezoneRule(String message) implements FilingEntryRule {
    @Override
    public List<String> check(FilingEntry item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
