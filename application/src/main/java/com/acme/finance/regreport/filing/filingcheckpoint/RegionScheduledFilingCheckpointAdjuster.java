package com.acme.finance.regreport.filing.filingcheckpoint;

import java.util.Map;

public record RegionScheduledFilingCheckpointAdjuster(
        Map<String, Double> factors) implements ScheduledFilingCheckpointFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ScheduledFilingCheckpoint item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
