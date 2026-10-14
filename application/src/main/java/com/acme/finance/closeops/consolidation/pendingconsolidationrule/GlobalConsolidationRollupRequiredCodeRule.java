package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationRollupRequiredCodeRule(String message) implements GlobalConsolidationRollupRule {
    @Override
    public List<String> check(GlobalConsolidationRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
