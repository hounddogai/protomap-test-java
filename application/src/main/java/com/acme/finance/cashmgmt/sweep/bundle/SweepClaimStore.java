package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps sweep claims by code. */
public interface SweepClaimStore {
    Optional<SweepClaim> find(String code);

    void save(SweepClaim item);

    boolean remove(String code);

    List<SweepClaim> list();
}
