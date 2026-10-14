package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedConsolidationEstimateRequiredCodeRule(
        String message) implements WeightedConsolidationEstimateRule {
    @Override
    public List<String> check(WeightedConsolidationEstimate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
