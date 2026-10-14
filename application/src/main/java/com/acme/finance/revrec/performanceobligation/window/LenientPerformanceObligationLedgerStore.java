package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;
import java.util.Optional;

/** Keeps lenient performance obligation ledgers by code. */
public interface LenientPerformanceObligationLedgerStore {
    Optional<LenientPerformanceObligationLedger> find(String code);

    void save(LenientPerformanceObligationLedger item);

    boolean remove(String code);

    List<LenientPerformanceObligationLedger> list();
}
