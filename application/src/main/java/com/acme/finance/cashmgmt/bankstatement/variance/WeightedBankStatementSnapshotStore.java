package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.List;
import java.util.Optional;

/** Keeps weighted bank statement snapshots by code. */
public interface WeightedBankStatementSnapshotStore {
    Optional<WeightedBankStatementSnapshot> find(String code);

    void save(WeightedBankStatementSnapshot item);

    boolean remove(String code);

    List<WeightedBankStatementSnapshot> list();
}
