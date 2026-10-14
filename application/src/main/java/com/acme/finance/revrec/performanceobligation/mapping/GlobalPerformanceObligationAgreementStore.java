package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.List;
import java.util.Optional;

/** Keeps global performance obligation agreements by code. */
public interface GlobalPerformanceObligationAgreementStore {
    Optional<GlobalPerformanceObligationAgreement> find(String code);

    void save(GlobalPerformanceObligationAgreement item);

    boolean remove(String code);

    List<GlobalPerformanceObligationAgreement> list();
}
