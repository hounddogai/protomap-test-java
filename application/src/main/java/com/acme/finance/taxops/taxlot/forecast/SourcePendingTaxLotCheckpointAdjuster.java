package com.acme.finance.taxops.taxlot.forecast;

import java.util.Map;

public record SourcePendingTaxLotCheckpointAdjuster(
        Map<String, Double> factors) implements PendingTaxLotCheckpointAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(PendingTaxLotCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
