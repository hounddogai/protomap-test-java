package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.Map;

public record LabelConsolidationDraftAdjuster(Map<String, Double> factors) implements ConsolidationDraftStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ConsolidationDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
