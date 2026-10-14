package com.acme.finance.taxops.filing.entry;

import java.util.ArrayList;
import java.util.List;

public record FilingEntryPinnedGuardRule(int limit) implements FilingEntryRule {
    @Override
    public List<String> check(FilingEntry item) {
        if (item.isPinned() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while pinned", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
