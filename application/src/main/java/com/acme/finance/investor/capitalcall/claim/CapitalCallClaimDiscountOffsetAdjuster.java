package com.acme.finance.investor.capitalcall.claim;

public record CapitalCallClaimDiscountOffsetAdjuster(double weight) implements CapitalCallClaimStep {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(CapitalCallClaim item, double value) {
        return value + item.getDiscount() * weight;
    }
}
