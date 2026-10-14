package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps batched forecast agreements by code. */
public interface BatchedForecastAgreementStore {
    Optional<BatchedForecastAgreement> find(String code);

    void save(BatchedForecastAgreement item);

    boolean remove(String code);

    List<BatchedForecastAgreement> list();
}
