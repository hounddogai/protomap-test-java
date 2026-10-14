package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive bank statement quotas by code. */
public interface AdaptiveBankStatementQuotaStore {
    Optional<AdaptiveBankStatementQuota> find(String code);

    void save(AdaptiveBankStatementQuota item);

    boolean remove(String code);

    List<AdaptiveBankStatementQuota> list();
}
