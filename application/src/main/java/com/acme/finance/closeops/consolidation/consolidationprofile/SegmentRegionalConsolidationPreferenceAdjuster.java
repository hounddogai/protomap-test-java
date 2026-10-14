package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.Map;

public record SegmentRegionalConsolidationPreferenceAdjuster(
        Map<String, Double> factors) implements RegionalConsolidationPreferenceModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(RegionalConsolidationPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
