package com.acme.finance.leasing.lease.leasethreshold;

import java.util.List;
import java.util.Optional;

/** Keeps strict lease cycles by code. */
public interface StrictLeaseCycleStore {
    Optional<StrictLeaseCycle> find(String code);

    void save(StrictLeaseCycle item);

    boolean remove(String code);

    List<StrictLeaseCycle> list();
}
