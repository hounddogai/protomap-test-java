package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationSummaryRequiredLabelRule(String message) implements ConsolidationSummaryRule {
    @Override
    public List<String> check(ConsolidationSummary item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
