package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public record JournalTierPinnedGuardRule(int limit) implements JournalTierRule {
    @Override
    public List<String> check(JournalTier item) {
        if (item.isPinned() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while pinned", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
