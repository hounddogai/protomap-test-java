package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.List;
import java.util.Optional;

/** Keeps receipt forecasts by code. */
public interface ReceiptForecastStore {
    Optional<ReceiptForecast> find(String code);

    void save(ReceiptForecast item);

    boolean remove(String code);

    List<ReceiptForecast> list();
}
