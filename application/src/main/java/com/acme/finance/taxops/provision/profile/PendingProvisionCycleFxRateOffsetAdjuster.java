package com.acme.finance.taxops.provision.profile;

public record PendingProvisionCycleFxRateOffsetAdjuster(double weight) implements PendingProvisionCycleAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(PendingProvisionCycle item, double value) {
        return value + item.getFxRate() * weight;
    }
}
