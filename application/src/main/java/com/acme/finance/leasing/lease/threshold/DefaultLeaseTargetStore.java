package com.acme.finance.leasing.lease.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps default lease targets by code. */
public interface DefaultLeaseTargetStore {
    Optional<DefaultLeaseTarget> find(String code);

    void save(DefaultLeaseTarget item);

    boolean remove(String code);

    List<DefaultLeaseTarget> list();
}
