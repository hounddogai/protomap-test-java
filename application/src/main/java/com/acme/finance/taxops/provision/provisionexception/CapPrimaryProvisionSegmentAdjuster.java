package com.acme.finance.taxops.provision.provisionexception;

public record CapPrimaryProvisionSegmentAdjuster(double cap) implements PrimaryProvisionSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryProvisionSegment item, double value) {
        return Math.min(value, cap);
    }
}
