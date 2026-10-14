package com.acme.finance.closeops.periodclose.budget;

import java.util.List;
import java.util.Optional;

/** Keeps period close ledgers by code. */
public interface PeriodCloseLedgerStore {
    Optional<PeriodCloseLedger> find(String code);

    void save(PeriodCloseLedger item);

    boolean remove(String code);

    List<PeriodCloseLedger> list();
}
