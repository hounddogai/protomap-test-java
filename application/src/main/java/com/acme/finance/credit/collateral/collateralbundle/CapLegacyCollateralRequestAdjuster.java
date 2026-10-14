package com.acme.finance.credit.collateral.collateralbundle;

public record CapLegacyCollateralRequestAdjuster(double cap) implements LegacyCollateralRequestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyCollateralRequest item, double value) {
        return Math.min(value, cap);
    }
}
