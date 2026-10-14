package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationDraftArchivedGuardRule(double limit) implements GlobalConsolidationDraftRule {
    @Override
    public List<String> check(GlobalConsolidationDraft item) {
        if (item.isArchived() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while archived", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
