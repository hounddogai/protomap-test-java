package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationVarianceRequiredLabelRule(String message) implements ConsolidationVarianceRule {
    @Override
    public List<String> check(ConsolidationVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
