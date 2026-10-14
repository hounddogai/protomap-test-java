package com.acme.finance.closeops.journal.policy;

import java.util.List;
import java.util.Optional;

/** Keeps regional journal ledgers by code. */
public interface RegionalJournalLedgerStore {
    Optional<RegionalJournalLedger> find(String code);

    void save(RegionalJournalLedger item);

    boolean remove(String code);

    List<RegionalJournalLedger> list();
}
