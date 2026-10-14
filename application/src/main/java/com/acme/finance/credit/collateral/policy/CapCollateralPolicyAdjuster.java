package com.acme.finance.credit.collateral.policy;

public record CapCollateralPolicyAdjuster(double cap) implements CollateralPolicyStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralPolicy item, double value) {
        return Math.min(value, cap);
    }
}
