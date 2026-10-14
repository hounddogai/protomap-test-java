package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record WeightedConsolidationEstimateVisibleGuardRule(int limit) implements WeightedConsolidationEstimateRule {
    @Override
    public List<String> check(WeightedConsolidationEstimate item) {
        if (item.isVisible() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while visible", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
