package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.List;

/** A rule a purchase card forecast must pass. Check returns its problems, or none. */
public interface PurchaseCardForecastRule {
    List<String> check(PurchaseCardForecast item);
}
