package com.acme.finance.leasing.lease.plan;

import java.util.List;
import java.util.Optional;

/** Keeps tiered lease scores by code. */
public interface TieredLeaseScoreStore {
    Optional<TieredLeaseScore> find(String code);

    void save(TieredLeaseScore item);

    boolean remove(String code);

    List<TieredLeaseScore> list();
}
