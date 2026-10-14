package com.acme.finance.credit.exposure.entry;

import java.util.List;
import java.util.Optional;

/** Keeps tiered exposure quotas by code. */
public interface TieredExposureQuotaStore {
    Optional<TieredExposureQuota> find(String code);

    void save(TieredExposureQuota item);

    boolean remove(String code);

    List<TieredExposureQuota> list();
}
