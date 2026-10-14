package com.acme.finance.spendctl.purchasecard.cardscore;

public final class PurchaseCardForecasts {
    private PurchaseCardForecasts() {}

    /** Starts a purchase card forecast in status created. */
    public static PurchaseCardForecast newPurchaseCardForecast(String code, String title) {
        return new PurchaseCardForecast(code, title, "", 0, 0.0, 0, "", PurchaseCardForecastStatus.CREATED);
    }
}
