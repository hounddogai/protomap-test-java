package com.acme.finance.closeops.journal.policy;

import java.util.List;
import java.util.Optional;

/** Keeps journal ledgers by code. */
public interface JournalLedgerStore {
    Optional<JournalLedger> find(String code);

    void save(JournalLedger item);

    boolean remove(String code);

    List<JournalLedger> list();
}
