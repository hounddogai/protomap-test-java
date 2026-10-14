package com.acme.finance.closeops.consolidation.rule;

import java.util.ArrayList;
import java.util.List;

public record FallbackConsolidationTargetRequiredCodeRule(String message) implements FallbackConsolidationTargetRule {
    @Override
    public List<String> check(FallbackConsolidationTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
