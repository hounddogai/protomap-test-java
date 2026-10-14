package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingEntryLimitRangeRule(int min, int max) implements RollingFilingEntryRule {
    @Override
    public List<String> check(RollingFilingEntry item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
