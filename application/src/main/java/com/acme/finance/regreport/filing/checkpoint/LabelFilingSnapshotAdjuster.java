package com.acme.finance.regreport.filing.checkpoint;

import java.util.Map;

public record LabelFilingSnapshotAdjuster(Map<String, Double> factors) implements FilingSnapshotStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FilingSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
