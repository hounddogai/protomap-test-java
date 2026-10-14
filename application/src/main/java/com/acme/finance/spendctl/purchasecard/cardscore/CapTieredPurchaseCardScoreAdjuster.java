package com.acme.finance.spendctl.purchasecard.cardscore;

public record CapTieredPurchaseCardScoreAdjuster(double cap) implements TieredPurchaseCardScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredPurchaseCardScore item, double value) {
        return Math.min(value, cap);
    }
}
