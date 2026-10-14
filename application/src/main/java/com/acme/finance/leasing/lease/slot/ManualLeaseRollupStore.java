package com.acme.finance.leasing.lease.slot;

import java.util.List;
import java.util.Optional;

/** Keeps manual lease rollups by code. */
public interface ManualLeaseRollupStore {
    Optional<ManualLeaseRollup> find(String code);

    void save(ManualLeaseRollup item);

    boolean remove(String code);

    List<ManualLeaseRollup> list();
}
