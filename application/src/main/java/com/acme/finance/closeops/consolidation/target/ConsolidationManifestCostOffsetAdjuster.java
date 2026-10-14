package com.acme.finance.closeops.consolidation.target;

public record ConsolidationManifestCostOffsetAdjuster(double weight) implements ConsolidationManifestAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(ConsolidationManifest item, double value) {
        return value + item.getCost() * weight;
    }
}
