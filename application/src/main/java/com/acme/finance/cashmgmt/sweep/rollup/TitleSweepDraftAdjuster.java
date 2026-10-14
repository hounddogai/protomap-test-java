package com.acme.finance.cashmgmt.sweep.rollup;

import java.util.Map;

public record TitleSweepDraftAdjuster(Map<String, Double> factors) implements SweepDraftModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(SweepDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
