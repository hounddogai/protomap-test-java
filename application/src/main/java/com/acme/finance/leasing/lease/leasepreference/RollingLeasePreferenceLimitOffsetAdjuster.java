package com.acme.finance.leasing.lease.leasepreference;

public record RollingLeasePreferenceLimitOffsetAdjuster(double weight) implements RollingLeasePreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(RollingLeasePreference item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
