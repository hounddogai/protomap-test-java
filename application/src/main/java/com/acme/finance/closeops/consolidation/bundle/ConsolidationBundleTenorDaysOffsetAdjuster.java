package com.acme.finance.closeops.consolidation.bundle;

public record ConsolidationBundleTenorDaysOffsetAdjuster(double weight) implements ConsolidationBundleModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(ConsolidationBundle item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
