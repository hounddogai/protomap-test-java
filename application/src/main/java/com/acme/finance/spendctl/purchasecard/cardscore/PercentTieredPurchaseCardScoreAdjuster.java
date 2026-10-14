package com.acme.finance.spendctl.purchasecard.cardscore;

public record PercentTieredPurchaseCardScoreAdjuster(double percent) implements TieredPurchaseCardScoreModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPurchaseCardScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
