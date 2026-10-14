package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement bundles by code. */
public interface BankStatementBundleStore {
    Optional<BankStatementBundle> find(String code);

    void save(BankStatementBundle item);

    boolean remove(String code);

    List<BankStatementBundle> list();
}
