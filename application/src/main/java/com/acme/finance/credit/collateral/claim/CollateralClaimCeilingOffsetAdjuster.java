package com.acme.finance.credit.collateral.claim;

public record CollateralClaimCeilingOffsetAdjuster(double weight) implements CollateralClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(CollateralClaim item, double value) {
        return value + item.getCeiling() * weight;
    }
}
