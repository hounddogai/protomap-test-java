package com.acme.finance.credit.collateral.collateralcycle;

public record MinimumAdaptiveCollateralClaimAdjuster(double minimum) implements AdaptiveCollateralClaimFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveCollateralClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
