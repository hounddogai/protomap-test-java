package com.acme.finance.spendctl.purchasecard.cardscore;

public record CapPurchaseCardForecastAdjuster(double cap) implements PurchaseCardForecastModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PurchaseCardForecast item, double value) {
        return Math.min(value, cap);
    }
}
