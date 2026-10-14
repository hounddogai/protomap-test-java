package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public record SeasonalConsolidationRollupRequiredCodeRule(String message) implements SeasonalConsolidationRollupRule {
    @Override
    public List<String> check(SeasonalConsolidationRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
