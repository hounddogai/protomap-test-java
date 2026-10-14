package com.acme.finance.leasing.amortization.policy;

public record TieredAmortizationClaimValueDateOffsetAdjuster(double weight) implements TieredAmortizationClaimModifier {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(TieredAmortizationClaim item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
