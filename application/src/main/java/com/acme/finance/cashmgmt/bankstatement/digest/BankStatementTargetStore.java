package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement targets by code. */
public interface BankStatementTargetStore {
    Optional<BankStatementTarget> find(String code);

    void save(BankStatementTarget item);

    boolean remove(String code);

    List<BankStatementTarget> list();
}
