package com.acme.finance.leasing.lease.slot;

import java.util.Map;

public record CountryManualLeaseRollupAdjuster(Map<String, Double> factors) implements ManualLeaseRollupFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(ManualLeaseRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
