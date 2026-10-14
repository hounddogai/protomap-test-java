package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationScorePinnedGuardRule(int limit) implements ReconciliationScoreRule {
    @Override
    public List<String> check(ReconciliationScore item) {
        if (item.isPinned() && item.getSequence() > limit) {
            return new ArrayList<>(List.of(
                    String.format("sequence %s exceeds %s while pinned", item.getSequence(), limit)));
        }
        return new ArrayList<>();
    }
}
