package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation windows by code. */
public interface PerformanceObligationWindowStore {
    Optional<PerformanceObligationWindow> find(String code);

    void save(PerformanceObligationWindow item);

    boolean remove(String code);

    List<PerformanceObligationWindow> list();
}
