package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement profiles by code. */
public interface BankStatementProfileStore {
    Optional<BankStatementProfile> find(String code);

    void save(BankStatementProfile item);

    boolean remove(String code);

    List<BankStatementProfile> list();
}
