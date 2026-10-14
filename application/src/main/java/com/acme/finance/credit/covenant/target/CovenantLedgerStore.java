package com.acme.finance.credit.covenant.target;

import java.util.List;
import java.util.Optional;

/** Keeps covenant ledgers by code. */
public interface CovenantLedgerStore {
    Optional<CovenantLedger> find(String code);

    void save(CovenantLedger item);

    boolean remove(String code);

    List<CovenantLedger> list();
}
