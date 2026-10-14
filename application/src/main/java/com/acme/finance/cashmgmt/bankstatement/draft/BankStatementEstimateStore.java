package com.acme.finance.cashmgmt.bankstatement.draft;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement estimates by code. */
public interface BankStatementEstimateStore {
    Optional<BankStatementEstimate> find(String code);

    void save(BankStatementEstimate item);

    boolean remove(String code);

    List<BankStatementEstimate> list();
}
