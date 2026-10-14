package com.acme.finance.taxops.provision.profile;

public record CapPendingProvisionCycleAdjuster(double cap) implements PendingProvisionCycleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingProvisionCycle item, double value) {
        return Math.min(value, cap);
    }
}
