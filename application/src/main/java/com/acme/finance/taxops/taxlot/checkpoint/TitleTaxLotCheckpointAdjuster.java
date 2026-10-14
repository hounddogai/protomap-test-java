package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.Map;

public record TitleTaxLotCheckpointAdjuster(Map<String, Double> factors) implements TaxLotCheckpointStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(TaxLotCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
