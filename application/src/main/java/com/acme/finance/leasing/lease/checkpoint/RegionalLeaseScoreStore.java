package com.acme.finance.leasing.lease.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps regional lease scores by code. */
public interface RegionalLeaseScoreStore {
    Optional<RegionalLeaseScore> find(String code);

    void save(RegionalLeaseScore item);

    boolean remove(String code);

    List<RegionalLeaseScore> list();
}
