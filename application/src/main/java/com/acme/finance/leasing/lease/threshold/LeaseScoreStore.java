package com.acme.finance.leasing.lease.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps lease scores by code. */
public interface LeaseScoreStore {
    Optional<LeaseScore> find(String code);

    void save(LeaseScore item);

    boolean remove(String code);

    List<LeaseScore> list();
}
