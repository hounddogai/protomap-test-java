package com.acme.finance.closeops.consolidation.cycle;

public record ConsolidationMappingAmountOffsetAdjuster(double weight) implements ConsolidationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(ConsolidationMapping item, double value) {
        return value + item.getAmount() * weight;
    }
}
