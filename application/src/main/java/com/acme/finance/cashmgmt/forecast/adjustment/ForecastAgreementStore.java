package com.acme.finance.cashmgmt.forecast.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps forecast agreements by code. */
public interface ForecastAgreementStore {
    Optional<ForecastAgreement> find(String code);

    void save(ForecastAgreement item);

    boolean remove(String code);

    List<ForecastAgreement> list();
}
