package com.acme.finance.taxops.nexus.recorditem;

public record CapAdaptiveNexusSummaryAdjuster(double cap) implements AdaptiveNexusSummaryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveNexusSummary item, double value) {
        return Math.min(value, cap);
    }
}
