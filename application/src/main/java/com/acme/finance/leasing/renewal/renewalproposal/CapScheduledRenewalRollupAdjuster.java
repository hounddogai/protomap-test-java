package com.acme.finance.leasing.renewal.renewalproposal;

public record CapScheduledRenewalRollupAdjuster(double cap) implements ScheduledRenewalRollupStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledRenewalRollup item, double value) {
        return Math.min(value, cap);
    }
}
