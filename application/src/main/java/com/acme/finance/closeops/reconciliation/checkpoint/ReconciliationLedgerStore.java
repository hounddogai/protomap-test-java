package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps reconciliation ledgers by code. */
public interface ReconciliationLedgerStore {
    Optional<ReconciliationLedger> find(String code);

    void save(ReconciliationLedger item);

    boolean remove(String code);

    List<ReconciliationLedger> list();
}
