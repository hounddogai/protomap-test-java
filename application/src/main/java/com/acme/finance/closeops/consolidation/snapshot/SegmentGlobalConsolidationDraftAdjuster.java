package com.acme.finance.closeops.consolidation.snapshot;

import java.util.Map;

public record SegmentGlobalConsolidationDraftAdjuster(
        Map<String, Double> factors) implements GlobalConsolidationDraftStep {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(GlobalConsolidationDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
