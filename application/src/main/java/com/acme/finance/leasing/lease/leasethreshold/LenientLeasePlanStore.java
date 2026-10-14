package com.acme.finance.leasing.lease.leasethreshold;

import java.util.List;
import java.util.Optional;

/** Keeps lenient lease plans by code. */
public interface LenientLeasePlanStore {
    Optional<LenientLeasePlan> find(String code);

    void save(LenientLeasePlan item);

    boolean remove(String code);

    List<LenientLeasePlan> list();
}
