package com.acme.finance.closeops.elimination.draft;

import java.util.Map;

public record LocaleEliminationDraftAdjuster(Map<String, Double> factors) implements EliminationDraftStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(EliminationDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
