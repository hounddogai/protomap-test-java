package com.acme.finance.taxops.provision.request;

public record CapFallbackProvisionRecordAdjuster(double cap) implements FallbackProvisionRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackProvisionRecord item, double value) {
        return Math.min(value, cap);
    }
}
