package com.acme.finance.revrec.schedule.metric;

import java.util.Map;

public record CountryBatchedScheduleLedgerAdjuster(Map<String, Double> factors) implements BatchedScheduleLedgerFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(BatchedScheduleLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
