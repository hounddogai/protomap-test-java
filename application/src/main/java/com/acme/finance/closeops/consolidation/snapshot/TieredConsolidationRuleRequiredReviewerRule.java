package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationRuleRequiredReviewerRule(String message) implements TieredConsolidationRuleRule {
    @Override
    public List<String> check(TieredConsolidationRule item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
