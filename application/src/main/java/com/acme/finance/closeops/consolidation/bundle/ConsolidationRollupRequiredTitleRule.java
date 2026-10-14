package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationRollupRequiredTitleRule(String message) implements ConsolidationRollupRule {
    @Override
    public List<String> check(ConsolidationRollup item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
