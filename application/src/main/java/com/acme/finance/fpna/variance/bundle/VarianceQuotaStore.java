package com.acme.finance.fpna.variance.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps variance quotas by code. */
public interface VarianceQuotaStore {
    Optional<VarianceQuota> find(String code);

    void save(VarianceQuota item);

    boolean remove(String code);

    List<VarianceQuota> list();
}
