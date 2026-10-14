package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.List;
import java.util.Optional;

/** Keeps pending bank statement entries by code. */
public interface PendingBankStatementEntryStore {
    Optional<PendingBankStatementEntry> find(String code);

    void save(PendingBankStatementEntry item);

    boolean remove(String code);

    List<PendingBankStatementEntry> list();
}
