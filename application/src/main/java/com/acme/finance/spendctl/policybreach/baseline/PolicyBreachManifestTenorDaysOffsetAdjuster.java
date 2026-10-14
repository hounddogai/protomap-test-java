package com.acme.finance.spendctl.policybreach.baseline;

public record PolicyBreachManifestTenorDaysOffsetAdjuster(double weight) implements PolicyBreachManifestModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(PolicyBreachManifest item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
