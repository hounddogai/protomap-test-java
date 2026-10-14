package com.acme.finance.regreport.statutoryreturn.template;

import java.util.List;
import java.util.Optional;

/** Keeps statutory return ledgers by code. */
public interface StatutoryReturnLedgerStore {
    Optional<StatutoryReturnLedger> find(String code);

    void save(StatutoryReturnLedger item);

    boolean remove(String code);

    List<StatutoryReturnLedger> list();
}
