package com.acme.finance.cashmgmt.pool.quota;

import java.util.List;
import java.util.Optional;

/** Keeps pool quotas by code. */
public interface PoolQuotaStore {
    Optional<PoolQuota> find(String code);

    void save(PoolQuota item);

    boolean remove(String code);

    List<PoolQuota> list();
}
