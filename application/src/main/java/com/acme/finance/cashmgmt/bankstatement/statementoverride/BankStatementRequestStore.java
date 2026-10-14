package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement requests by code. */
public interface BankStatementRequestStore {
    Optional<BankStatementRequest> find(String code);

    void save(BankStatementRequest item);

    boolean remove(String code);

    List<BankStatementRequest> list();
}
