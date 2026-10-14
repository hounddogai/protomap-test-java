package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyTaxReturnWindowPinnedGuardRule(int limit) implements LegacyTaxReturnWindowRule {
    @Override
    public List<String> check(LegacyTaxReturnWindow item) {
        if (item.isPinned() && item.getWindowDays() > limit) {
            return new ArrayList<>(List.of(
                    String.format("window days %s exceeds %s while pinned", item.getWindowDays(), limit)));
        }
        return new ArrayList<>();
    }
}
