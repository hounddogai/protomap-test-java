package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card forecasts by code. */
public interface PurchaseCardForecastStore {
    Optional<PurchaseCardForecast> find(String code);

    void save(PurchaseCardForecast item);

    boolean remove(String code);

    List<PurchaseCardForecast> list();
}
