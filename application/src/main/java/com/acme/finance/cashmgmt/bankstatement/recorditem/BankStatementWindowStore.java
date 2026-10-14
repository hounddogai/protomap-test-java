package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement windows by code. */
public interface BankStatementWindowStore {
    Optional<BankStatementWindow> find(String code);

    void save(BankStatementWindow item);

    boolean remove(String code);

    List<BankStatementWindow> list();
}
