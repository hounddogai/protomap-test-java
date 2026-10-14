package com.acme.finance.taxops.nexus.schedule;

public record PercentPendingNexusMappingAdjuster(double percent) implements PendingNexusMappingStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingNexusMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
