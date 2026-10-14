package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredPurchaseCardScoreAdjuster(double step) implements TieredPurchaseCardScoreModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredPurchaseCardScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
