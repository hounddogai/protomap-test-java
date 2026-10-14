package com.acme.finance.regreport.filing.metric;

import java.util.Map;

public record RegionScheduledFilingLedgerAdjuster(Map<String, Double> factors) implements ScheduledFilingLedgerStep {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(ScheduledFilingLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
