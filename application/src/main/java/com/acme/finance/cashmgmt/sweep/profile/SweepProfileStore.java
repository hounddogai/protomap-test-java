package com.acme.finance.cashmgmt.sweep.profile;

import java.util.List;
import java.util.Optional;

/** Keeps sweep profiles by code. */
public interface SweepProfileStore {
    Optional<SweepProfile> find(String code);

    void save(SweepProfile item);

    boolean remove(String code);

    List<SweepProfile> list();
}
