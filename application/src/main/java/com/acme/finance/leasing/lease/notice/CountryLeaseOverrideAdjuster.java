package com.acme.finance.leasing.lease.notice;

import java.util.Map;

public record CountryLeaseOverrideAdjuster(Map<String, Double> factors) implements LeaseOverrideStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(LeaseOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
