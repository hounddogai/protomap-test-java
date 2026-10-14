package com.acme.finance.cashmgmt.sweep.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps sweep quotas by code. */
public interface SweepQuotaStore {
    Optional<SweepQuota> find(String code);

    void save(SweepQuota item);

    boolean remove(String code);

    List<SweepQuota> list();
}
