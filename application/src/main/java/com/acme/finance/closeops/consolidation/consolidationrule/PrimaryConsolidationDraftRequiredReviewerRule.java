package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.ArrayList;
import java.util.List;

public record PrimaryConsolidationDraftRequiredReviewerRule(String message) implements PrimaryConsolidationDraftRule {
    @Override
    public List<String> check(PrimaryConsolidationDraft item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
