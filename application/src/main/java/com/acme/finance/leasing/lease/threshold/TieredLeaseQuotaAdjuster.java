package com.acme.finance.leasing.lease.threshold;

import java.util.List;

public record TieredLeaseQuotaAdjuster(List<Double> bounds, List<Double> rates) implements LeaseQuotaStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LeaseQuota item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
