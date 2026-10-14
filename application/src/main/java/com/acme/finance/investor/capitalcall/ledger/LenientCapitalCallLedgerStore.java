package com.acme.finance.investor.capitalcall.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps lenient capital call ledgers by code. */
public interface LenientCapitalCallLedgerStore {
    Optional<LenientCapitalCallLedger> find(String code);

    void save(LenientCapitalCallLedger item);

    boolean remove(String code);

    List<LenientCapitalCallLedger> list();
}
