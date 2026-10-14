package com.acme.finance.investor.nav.batch;

import java.util.List;
import java.util.Optional;

/** Keeps nav ledgers by code. */
public interface NavLedgerStore {
    Optional<NavLedger> find(String code);

    void save(NavLedger item);

    boolean remove(String code);

    List<NavLedger> list();
}
