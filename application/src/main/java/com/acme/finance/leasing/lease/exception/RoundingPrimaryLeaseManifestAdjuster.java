package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryLeaseManifestAdjuster(double step) implements PrimaryLeaseManifestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryLeaseManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
