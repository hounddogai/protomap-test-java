package com.acme.finance.investor.capitalcall.budget;

import java.util.List;
import java.util.Optional;

/** Keeps capital call quotas by code. */
public interface CapitalCallQuotaStore {
    Optional<CapitalCallQuota> find(String code);

    void save(CapitalCallQuota item);

    boolean remove(String code);

    List<CapitalCallQuota> list();
}
