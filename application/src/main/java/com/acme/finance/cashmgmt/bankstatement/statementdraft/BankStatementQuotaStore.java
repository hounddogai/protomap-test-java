package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import java.util.List;
import java.util.Optional;

/** Keeps bank statement quotas by code. */
public interface BankStatementQuotaStore {
    Optional<BankStatementQuota> find(String code);

    void save(BankStatementQuota item);

    boolean remove(String code);

    List<BankStatementQuota> list();
}
