package com.acme.finance.taxops.nexus.budget;

public record CapNexusQuotaAdjuster(double cap) implements NexusQuotaFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusQuota item, double value) {
        return Math.min(value, cap);
    }
}
