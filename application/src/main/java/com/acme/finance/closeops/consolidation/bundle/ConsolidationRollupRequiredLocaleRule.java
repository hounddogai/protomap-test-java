package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationRollupRequiredLocaleRule(String message) implements ConsolidationRollupRule {
    @Override
    public List<String> check(ConsolidationRollup item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
