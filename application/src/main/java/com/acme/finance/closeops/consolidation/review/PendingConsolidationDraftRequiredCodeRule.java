package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationDraftRequiredCodeRule(String message) implements PendingConsolidationDraftRule {
    @Override
    public List<String> check(PendingConsolidationDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
