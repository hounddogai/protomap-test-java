package com.acme.finance.investor.capitalcall.callestimate;

import java.util.List;
import java.util.Optional;

/** Keeps capital call ledgers by code. */
public interface CapitalCallLedgerStore {
    Optional<CapitalCallLedger> find(String code);

    void save(CapitalCallLedger item);

    boolean remove(String code);

    List<CapitalCallLedger> list();
}
