package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public record FilingEntryTimezoneLengthRule(int maxLength) implements FilingEntryRule {
    @Override
    public List<String> check(FilingEntry item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
