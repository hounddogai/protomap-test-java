package com.acme.finance.revrec.schedule.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps schedule quotas by code. */
public interface ScheduleQuotaStore {
    Optional<ScheduleQuota> find(String code);

    void save(ScheduleQuota item);

    boolean remove(String code);

    List<ScheduleQuota> list();
}
