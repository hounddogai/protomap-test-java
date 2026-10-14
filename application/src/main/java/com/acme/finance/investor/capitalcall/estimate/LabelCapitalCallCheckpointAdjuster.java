package com.acme.finance.investor.capitalcall.estimate;

import java.util.Map;

public record LabelCapitalCallCheckpointAdjuster(Map<String, Double> factors) implements CapitalCallCheckpointAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CapitalCallCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
