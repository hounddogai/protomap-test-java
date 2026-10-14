package com.acme.finance.closeops.elimination.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps elimination ledgers by code. */
public interface EliminationLedgerStore {
    Optional<EliminationLedger> find(String code);

    void save(EliminationLedger item);

    boolean remove(String code);

    List<EliminationLedger> list();
}
