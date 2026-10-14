package com.acme.finance.revrec.performanceobligation.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation ledgers by code. */
public interface PerformanceObligationLedgerStore {
    Optional<PerformanceObligationLedger> find(String code);

    void save(PerformanceObligationLedger item);

    boolean remove(String code);

    List<PerformanceObligationLedger> list();
}
