package com.acme.finance.credit.collateral.collateralbundle;

public record LegacyCollateralRequestVersionOffsetAdjuster(double weight) implements LegacyCollateralRequestAdjuster {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(LegacyCollateralRequest item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
