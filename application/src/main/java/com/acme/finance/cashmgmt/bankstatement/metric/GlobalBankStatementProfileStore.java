package com.acme.finance.cashmgmt.bankstatement.metric;

import java.util.List;
import java.util.Optional;

/** Keeps global bank statement profiles by code. */
public interface GlobalBankStatementProfileStore {
    Optional<GlobalBankStatementProfile> find(String code);

    void save(GlobalBankStatementProfile item);

    boolean remove(String code);

    List<GlobalBankStatementProfile> list();
}
