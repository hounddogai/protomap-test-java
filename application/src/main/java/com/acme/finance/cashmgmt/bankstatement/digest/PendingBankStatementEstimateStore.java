package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.List;
import java.util.Optional;

/** Keeps pending bank statement estimates by code. */
public interface PendingBankStatementEstimateStore {
    Optional<PendingBankStatementEstimate> find(String code);

    void save(PendingBankStatementEstimate item);

    boolean remove(String code);

    List<PendingBankStatementEstimate> list();
}
