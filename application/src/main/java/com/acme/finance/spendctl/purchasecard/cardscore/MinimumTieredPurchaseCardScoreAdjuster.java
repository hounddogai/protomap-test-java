package com.acme.finance.spendctl.purchasecard.cardscore;

public record MinimumTieredPurchaseCardScoreAdjuster(double minimum) implements TieredPurchaseCardScoreModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredPurchaseCardScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
