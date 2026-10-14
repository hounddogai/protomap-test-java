package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.List;
import java.util.Optional;

/** Keeps legacy cash position quotas by code. */
public interface LegacyCashPositionQuotaStore {
    Optional<LegacyCashPositionQuota> find(String code);

    void save(LegacyCashPositionQuota item);

    boolean remove(String code);

    List<LegacyCashPositionQuota> list();
}
