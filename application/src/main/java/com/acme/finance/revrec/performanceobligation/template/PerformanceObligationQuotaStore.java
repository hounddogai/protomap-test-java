package com.acme.finance.revrec.performanceobligation.template;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation quotas by code. */
public interface PerformanceObligationQuotaStore {
    Optional<PerformanceObligationQuota> find(String code);

    void save(PerformanceObligationQuota item);

    boolean remove(String code);

    List<PerformanceObligationQuota> list();
}
