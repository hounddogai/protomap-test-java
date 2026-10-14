package com.acme.finance.closeops.consolidation.target;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationTargetRequiredDescriptionRule(String message) implements ConsolidationTargetRule {
    @Override
    public List<String> check(ConsolidationTarget item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
