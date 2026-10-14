package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationRollupRequiredTitleRule(String message) implements GlobalConsolidationRollupRule {
    @Override
    public List<String> check(GlobalConsolidationRollup item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
