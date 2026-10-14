package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record LegacyEliminationTierPinnedGuardRule(int limit) implements LegacyEliminationTierRule {
    @Override
    public List<String> check(LegacyEliminationTier item) {
        if (item.isPinned() && item.getSequence() > limit) {
            return new ArrayList<>(List.of(
                    String.format("sequence %s exceeds %s while pinned", item.getSequence(), limit)));
        }
        return new ArrayList<>();
    }
}
