package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public record AdaptivePurchaseCardExceptionInterestRateOffsetAdjuster(
        double weight) implements AdaptivePurchaseCardExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(AdaptivePurchaseCardException item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
