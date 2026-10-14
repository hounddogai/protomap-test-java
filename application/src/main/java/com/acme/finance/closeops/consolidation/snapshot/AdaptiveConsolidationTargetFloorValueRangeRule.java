package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveConsolidationTargetFloorValueRangeRule(
        double min,
        double max) implements AdaptiveConsolidationTargetRule {
    @Override
    public List<String> check(AdaptiveConsolidationTarget item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
