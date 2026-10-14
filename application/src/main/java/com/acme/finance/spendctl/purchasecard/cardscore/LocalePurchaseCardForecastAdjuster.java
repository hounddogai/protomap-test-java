package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.Map;

public record LocalePurchaseCardForecastAdjuster(Map<String, Double> factors) implements PurchaseCardForecastModifier {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(PurchaseCardForecast item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
