package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.List;

public record TieredTieredPurchaseCardScoreAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredPurchaseCardScoreModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredPurchaseCardScore item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
