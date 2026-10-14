package com.acme.finance.leasing.lease.baseline;

import java.util.Map;

public record CountryLeaseBaselineAdjuster(Map<String, Double> factors) implements LeaseBaselineFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(LeaseBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
