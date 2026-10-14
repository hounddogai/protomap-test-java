package com.acme.finance.credit.limitbreach.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach quotas by code. */
public interface LimitBreachQuotaStore {
    Optional<LimitBreachQuota> find(String code);

    void save(LimitBreachQuota item);

    boolean remove(String code);

    List<LimitBreachQuota> list();
}
