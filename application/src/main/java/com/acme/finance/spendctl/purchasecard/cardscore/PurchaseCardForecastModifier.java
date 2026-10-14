package com.acme.finance.spendctl.purchasecard.cardscore;

/** One step of the purchase card forecast calculation. */
public interface PurchaseCardForecastModifier {
    String describe();

    double adjust(PurchaseCardForecast item, double value);
}
