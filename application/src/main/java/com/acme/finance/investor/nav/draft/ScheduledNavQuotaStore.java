package com.acme.finance.investor.nav.draft;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled nav quotas by code. */
public interface ScheduledNavQuotaStore {
    Optional<ScheduledNavQuota> find(String code);

    void save(ScheduledNavQuota item);

    boolean remove(String code);

    List<ScheduledNavQuota> list();
}
