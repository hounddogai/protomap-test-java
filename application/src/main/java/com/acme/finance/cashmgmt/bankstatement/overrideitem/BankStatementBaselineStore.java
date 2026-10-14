package com.acme.finance.cashmgmt.bankstatement.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement baselines by code. */
public interface BankStatementBaselineStore {
    Optional<BankStatementBaseline> find(String code);

    void save(BankStatementBaseline item);

    boolean remove(String code);

    List<BankStatementBaseline> list();
}
