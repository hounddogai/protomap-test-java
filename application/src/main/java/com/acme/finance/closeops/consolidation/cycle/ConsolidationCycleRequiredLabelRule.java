package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationCycleRequiredLabelRule(String message) implements ConsolidationCycleRule {
    @Override
    public List<String> check(ConsolidationCycle item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
