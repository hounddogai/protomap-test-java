package com.acme.finance.closeops.consolidation.cycle;

public record MinimumConsolidationMappingAdjuster(double minimum) implements ConsolidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ConsolidationMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
