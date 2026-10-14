package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.List;

public record TieredFallbackPurchaseCardPolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackPurchaseCardPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackPurchaseCardPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
