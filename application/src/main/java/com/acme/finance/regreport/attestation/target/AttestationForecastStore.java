package com.acme.finance.regreport.attestation.target;

import java.util.List;
import java.util.Optional;

/** Keeps attestation forecasts by code. */
public interface AttestationForecastStore {
    Optional<AttestationForecast> find(String code);

    void save(AttestationForecast item);

    boolean remove(String code);

    List<AttestationForecast> list();
}
