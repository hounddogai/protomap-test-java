package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps policy breach quotas by code. */
public interface PolicyBreachQuotaStore {
    Optional<PolicyBreachQuota> find(String code);

    void save(PolicyBreachQuota item);

    boolean remove(String code);

    List<PolicyBreachQuota> list();
}
