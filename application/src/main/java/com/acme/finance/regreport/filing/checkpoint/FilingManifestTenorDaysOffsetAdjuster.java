package com.acme.finance.regreport.filing.checkpoint;

public record FilingManifestTenorDaysOffsetAdjuster(double weight) implements FilingManifestModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(FilingManifest item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
