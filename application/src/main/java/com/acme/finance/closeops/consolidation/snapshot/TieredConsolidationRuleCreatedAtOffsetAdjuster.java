package com.acme.finance.closeops.consolidation.snapshot;

public record TieredConsolidationRuleCreatedAtOffsetAdjuster(double weight) implements TieredConsolidationRuleFactor {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(TieredConsolidationRule item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
