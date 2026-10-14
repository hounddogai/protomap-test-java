package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingConsolidationMappingAdjuster(double step) implements ConsolidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ConsolidationMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
