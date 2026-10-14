package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingEntryNameLengthRule(int maxLength) implements RollingFilingEntryRule {
    @Override
    public List<String> check(RollingFilingEntry item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
