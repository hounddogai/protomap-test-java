package com.acme.finance.credit.collateral.policy;

public record CollateralPolicyRetriesOffsetAdjuster(double weight) implements CollateralPolicyStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(CollateralPolicy item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
