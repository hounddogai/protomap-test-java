package com.acme.finance.spendctl.purchasecard.cardscore;

public record PercentPurchaseCardForecastAdjuster(double percent) implements PurchaseCardForecastModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PurchaseCardForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
