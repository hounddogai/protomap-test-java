package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement overrides by code. */
public interface BankStatementOverrideStore {
    Optional<BankStatementOverride> find(String code);

    void save(BankStatementOverride item);

    boolean remove(String code);

    List<BankStatementOverride> list();
}
