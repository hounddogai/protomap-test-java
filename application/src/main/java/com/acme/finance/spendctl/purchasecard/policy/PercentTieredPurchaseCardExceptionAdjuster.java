package com.acme.finance.spendctl.purchasecard.policy;

public record PercentTieredPurchaseCardExceptionAdjuster(
        double percent) implements TieredPurchaseCardExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPurchaseCardException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
