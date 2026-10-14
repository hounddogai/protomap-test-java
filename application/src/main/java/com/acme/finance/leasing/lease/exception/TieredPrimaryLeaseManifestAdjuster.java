package com.acme.finance.leasing.lease.exception;

import java.util.List;

public record TieredPrimaryLeaseManifestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryLeaseManifestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryLeaseManifest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
