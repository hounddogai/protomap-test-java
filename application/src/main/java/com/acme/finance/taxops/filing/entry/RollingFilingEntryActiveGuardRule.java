package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingEntryActiveGuardRule(int limit) implements RollingFilingEntryRule {
    @Override
    public List<String> check(RollingFilingEntry item) {
        if (item.isActive() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(String.format("limit %s exceeds %s while active", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
