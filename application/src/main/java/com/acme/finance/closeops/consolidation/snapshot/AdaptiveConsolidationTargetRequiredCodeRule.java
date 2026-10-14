package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveConsolidationTargetRequiredCodeRule(String message) implements AdaptiveConsolidationTargetRule {
    @Override
    public List<String> check(AdaptiveConsolidationTarget item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
