package com.acme.finance.investor.nav.slot;

import java.util.List;
import java.util.Optional;

/** Keeps nav quotas by code. */
public interface NavQuotaStore {
    Optional<NavQuota> find(String code);

    void save(NavQuota item);

    boolean remove(String code);

    List<NavQuota> list();
}
