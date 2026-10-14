package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationAdjustmentRequiredTitleRule(String message) implements ConsolidationAdjustmentRule {
    @Override
    public List<String> check(ConsolidationAdjustment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
