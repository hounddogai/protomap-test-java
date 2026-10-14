package com.acme.finance.leasing.lease.leasethreshold;

import java.util.Map;

public record UnitLeaseRequestAdjuster(Map<String, Double> factors) implements LeaseRequestAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(LeaseRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
