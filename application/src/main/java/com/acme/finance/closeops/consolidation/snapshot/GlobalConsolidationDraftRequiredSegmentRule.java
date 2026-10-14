package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationDraftRequiredSegmentRule(String message) implements GlobalConsolidationDraftRule {
    @Override
    public List<String> check(GlobalConsolidationDraft item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
