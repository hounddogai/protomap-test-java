package com.acme.finance.credit.collateral.collateralestimate;

public record MinimumCollateralLedgerAdjuster(double minimum) implements CollateralLedgerStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
