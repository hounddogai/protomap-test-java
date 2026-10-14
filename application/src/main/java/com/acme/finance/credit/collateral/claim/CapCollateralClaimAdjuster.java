package com.acme.finance.credit.collateral.claim;

public record CapCollateralClaimAdjuster(double cap) implements CollateralClaimAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CollateralClaim item, double value) {
        return Math.min(value, cap);
    }
}
