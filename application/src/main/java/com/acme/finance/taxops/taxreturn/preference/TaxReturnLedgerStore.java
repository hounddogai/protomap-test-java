package com.acme.finance.taxops.taxreturn.preference;

import java.util.List;
import java.util.Optional;

/** Keeps tax return ledgers by code. */
public interface TaxReturnLedgerStore {
    Optional<TaxReturnLedger> find(String code);

    void save(TaxReturnLedger item);

    boolean remove(String code);

    List<TaxReturnLedger> list();
}
