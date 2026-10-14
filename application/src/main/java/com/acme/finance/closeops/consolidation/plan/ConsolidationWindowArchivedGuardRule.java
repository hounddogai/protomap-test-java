package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationWindowArchivedGuardRule(int limit) implements ConsolidationWindowRule {
    @Override
    public List<String> check(ConsolidationWindow item) {
        if (item.isArchived() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while archived", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
