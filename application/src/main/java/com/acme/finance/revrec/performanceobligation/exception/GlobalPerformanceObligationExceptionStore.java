package com.acme.finance.revrec.performanceobligation.exception;

import java.util.List;
import java.util.Optional;

/** Keeps global performance obligation exceptions by code. */
public interface GlobalPerformanceObligationExceptionStore {
    Optional<GlobalPerformanceObligationException> find(String code);

    void save(GlobalPerformanceObligationException item);

    boolean remove(String code);

    List<GlobalPerformanceObligationException> list();
}
