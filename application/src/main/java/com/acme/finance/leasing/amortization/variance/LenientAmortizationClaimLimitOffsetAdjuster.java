package com.acme.finance.leasing.amortization.variance;

public record LenientAmortizationClaimLimitOffsetAdjuster(double weight) implements LenientAmortizationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(LenientAmortizationClaim item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
