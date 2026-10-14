package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationRollupRequiredCodeRule(String message) implements FallbackConsolidationRollupRule {
    @Override
    public List<String> check(FallbackConsolidationRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
