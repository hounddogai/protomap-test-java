package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement variances by code. */
public interface BankStatementVarianceStore {
    Optional<BankStatementVariance> find(String code);

    void save(BankStatementVariance item);

    boolean remove(String code);

    List<BankStatementVariance> list();
}
