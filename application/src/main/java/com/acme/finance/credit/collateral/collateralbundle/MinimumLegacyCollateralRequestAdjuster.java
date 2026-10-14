package com.acme.finance.credit.collateral.collateralbundle;

public record MinimumLegacyCollateralRequestAdjuster(double minimum) implements LegacyCollateralRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyCollateralRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
