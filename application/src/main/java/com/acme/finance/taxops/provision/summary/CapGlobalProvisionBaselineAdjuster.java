package com.acme.finance.taxops.provision.summary;

public record CapGlobalProvisionBaselineAdjuster(double cap) implements GlobalProvisionBaselineFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalProvisionBaseline item, double value) {
        return Math.min(value, cap);
    }
}
