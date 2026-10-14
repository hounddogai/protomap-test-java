package com.acme.finance.leasing.lease.slot;

import java.util.List;
import java.util.Optional;

/** Keeps lease tiers by code. */
public interface LeaseTierStore {
    Optional<LeaseTier> find(String code);

    void save(LeaseTier item);

    boolean remove(String code);

    List<LeaseTier> list();
}
