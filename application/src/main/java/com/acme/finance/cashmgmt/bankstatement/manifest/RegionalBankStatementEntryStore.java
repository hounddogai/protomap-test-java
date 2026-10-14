package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps regional bank statement entries by code. */
public interface RegionalBankStatementEntryStore {
    Optional<RegionalBankStatementEntry> find(String code);

    void save(RegionalBankStatementEntry item);

    boolean remove(String code);

    List<RegionalBankStatementEntry> list();
}
