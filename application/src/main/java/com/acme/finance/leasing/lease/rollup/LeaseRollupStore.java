package com.acme.finance.leasing.lease.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps lease rollups by code. */
public interface LeaseRollupStore {
    Optional<LeaseRollup> find(String code);

    void save(LeaseRollup item);

    boolean remove(String code);

    List<LeaseRollup> list();
}
