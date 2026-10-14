package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps global performance obligation windows by code. */
public interface GlobalPerformanceObligationWindowStore {
    Optional<GlobalPerformanceObligationWindow> find(String code);

    void save(GlobalPerformanceObligationWindow item);

    boolean remove(String code);

    List<GlobalPerformanceObligationWindow> list();
}
