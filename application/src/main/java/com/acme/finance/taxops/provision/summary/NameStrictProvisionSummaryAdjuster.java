package com.acme.finance.taxops.provision.summary;

import java.util.Map;

public record NameStrictProvisionSummaryAdjuster(Map<String, Double> factors) implements StrictProvisionSummaryStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictProvisionSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
