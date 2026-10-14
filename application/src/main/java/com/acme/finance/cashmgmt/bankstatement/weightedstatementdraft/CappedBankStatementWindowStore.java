package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;
import java.util.Optional;

/** Keeps capped bank statement windows by code. */
public interface CappedBankStatementWindowStore {
    Optional<CappedBankStatementWindow> find(String code);

    void save(CappedBankStatementWindow item);

    boolean remove(String code);

    List<CappedBankStatementWindow> list();
}
