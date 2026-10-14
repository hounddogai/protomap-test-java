package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement snapshots by code. */
public interface BankStatementSnapshotStore {
    Optional<BankStatementSnapshot> find(String code);

    void save(BankStatementSnapshot item);

    boolean remove(String code);

    List<BankStatementSnapshot> list();
}
