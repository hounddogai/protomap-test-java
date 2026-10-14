package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement metrics by code. */
public interface BankStatementMetricStore {
    Optional<BankStatementMetric> find(String code);

    void save(BankStatementMetric item);

    boolean remove(String code);

    List<BankStatementMetric> list();
}
