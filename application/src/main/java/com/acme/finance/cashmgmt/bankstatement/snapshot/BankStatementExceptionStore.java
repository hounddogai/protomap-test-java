package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement exceptions by code. */
public interface BankStatementExceptionStore {
    Optional<BankStatementException> find(String code);

    void save(BankStatementException item);

    boolean remove(String code);

    List<BankStatementException> list();
}
