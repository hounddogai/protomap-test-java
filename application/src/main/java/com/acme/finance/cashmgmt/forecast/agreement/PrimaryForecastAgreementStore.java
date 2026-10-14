package com.acme.finance.cashmgmt.forecast.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps primary forecast agreements by code. */
public interface PrimaryForecastAgreementStore {
    Optional<PrimaryForecastAgreement> find(String code);

    void save(PrimaryForecastAgreement item);

    boolean remove(String code);

    List<PrimaryForecastAgreement> list();
}
