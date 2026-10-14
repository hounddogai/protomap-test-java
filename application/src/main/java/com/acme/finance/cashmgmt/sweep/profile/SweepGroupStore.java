package com.acme.finance.cashmgmt.sweep.profile;

import java.util.List;
import java.util.Optional;

/** Keeps sweep groups by code. */
public interface SweepGroupStore {
    Optional<SweepGroup> find(String code);

    void save(SweepGroup item);

    boolean remove(String code);

    List<SweepGroup> list();
}
