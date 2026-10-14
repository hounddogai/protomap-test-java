package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement rollups by code. */
public interface BankStatementRollupStore {
    Optional<BankStatementRollup> find(String code);

    void save(BankStatementRollup item);

    boolean remove(String code);

    List<BankStatementRollup> list();
}
