package com.acme.finance.credit.collateral.policy;

public record MinimumCollateralPolicyAdjuster(double minimum) implements CollateralPolicyStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CollateralPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
