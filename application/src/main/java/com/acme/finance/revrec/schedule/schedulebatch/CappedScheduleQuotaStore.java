package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.List;
import java.util.Optional;

/** Keeps capped schedule quotas by code. */
public interface CappedScheduleQuotaStore {
    Optional<CappedScheduleQuota> find(String code);

    void save(CappedScheduleQuota item);

    boolean remove(String code);

    List<CappedScheduleQuota> list();
}
