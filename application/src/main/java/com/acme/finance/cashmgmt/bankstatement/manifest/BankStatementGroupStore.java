package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement groups by code. */
public interface BankStatementGroupStore {
    Optional<BankStatementGroup> find(String code);

    void save(BankStatementGroup item);

    boolean remove(String code);

    List<BankStatementGroup> list();
}
