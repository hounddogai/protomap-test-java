package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps pending performance obligation agreements by code. */
public interface PendingPerformanceObligationAgreementStore {
    Optional<PendingPerformanceObligationAgreement> find(String code);

    void save(PendingPerformanceObligationAgreement item);

    boolean remove(String code);

    List<PendingPerformanceObligationAgreement> list();
}
