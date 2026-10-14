package com.acme.finance.leasing.lease.leaserollup;

import java.util.List;
import java.util.Optional;

/** Keeps lease cycles by code. */
public interface LeaseCycleStore {
    Optional<LeaseCycle> find(String code);

    void save(LeaseCycle item);

    boolean remove(String code);

    List<LeaseCycle> list();
}
