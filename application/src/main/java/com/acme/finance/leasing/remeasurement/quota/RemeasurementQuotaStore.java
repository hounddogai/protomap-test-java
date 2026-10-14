package com.acme.finance.leasing.remeasurement.quota;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement quotas by code. */
public interface RemeasurementQuotaStore {
    Optional<RemeasurementQuota> find(String code);

    void save(RemeasurementQuota item);

    boolean remove(String code);

    List<RemeasurementQuota> list();
}
