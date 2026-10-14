package com.acme.finance.closeops.consolidation.cycle;

public record PercentConsolidationMappingAdjuster(double percent) implements ConsolidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ConsolidationMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
