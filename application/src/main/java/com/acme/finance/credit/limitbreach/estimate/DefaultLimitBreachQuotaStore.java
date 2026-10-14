package com.acme.finance.credit.limitbreach.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps default limit breach quotas by code. */
public interface DefaultLimitBreachQuotaStore {
    Optional<DefaultLimitBreachQuota> find(String code);

    void save(DefaultLimitBreachQuota item);

    boolean remove(String code);

    List<DefaultLimitBreachQuota> list();
}
