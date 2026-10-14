package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement batches by code. */
public interface BankStatementBatchStore {
    Optional<BankStatementBatch> find(String code);

    void save(BankStatementBatch item);

    boolean remove(String code);

    List<BankStatementBatch> list();
}
