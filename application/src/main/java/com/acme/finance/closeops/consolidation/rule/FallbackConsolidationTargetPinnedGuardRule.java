package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationTargetPinnedGuardRule(int limit) implements FallbackConsolidationTargetRule {
    @Override
    public List<String> check(FallbackConsolidationTarget item) {
        if (item.isPinned() && item.getRetries() > limit) {
            return new ArrayList<>(List.of(
                    String.format("retries %s exceeds %s while pinned", item.getRetries(), limit)));
        }
        return new ArrayList<>();
    }
}
