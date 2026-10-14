package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.List;
import java.util.Optional;

/** Keeps manual bank statement groups by code. */
public interface ManualBankStatementGroupStore {
    Optional<ManualBankStatementGroup> find(String code);

    void save(ManualBankStatementGroup item);

    boolean remove(String code);

    List<ManualBankStatementGroup> list();
}
