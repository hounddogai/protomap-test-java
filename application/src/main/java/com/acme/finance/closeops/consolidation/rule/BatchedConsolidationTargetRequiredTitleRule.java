package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record BatchedConsolidationTargetRequiredTitleRule(String message) implements BatchedConsolidationTargetRule {
    @Override
    public List<String> check(BatchedConsolidationTarget item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
