package com.acme.finance.leasing.renewal.summary;

import java.util.Map;

public record NameRenewalSummaryAdjuster(Map<String, Double> factors) implements RenewalSummaryAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RenewalSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
