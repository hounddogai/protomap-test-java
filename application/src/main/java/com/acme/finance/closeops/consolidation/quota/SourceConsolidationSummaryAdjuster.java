package com.acme.finance.closeops.consolidation.quota;

import java.util.Map;

public record SourceConsolidationSummaryAdjuster(Map<String, Double> factors) implements ConsolidationSummaryAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(ConsolidationSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
