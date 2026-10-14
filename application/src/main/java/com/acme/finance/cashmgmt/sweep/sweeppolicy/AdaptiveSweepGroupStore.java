package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive sweep groups by code. */
public interface AdaptiveSweepGroupStore {
    Optional<AdaptiveSweepGroup> find(String code);

    void save(AdaptiveSweepGroup item);

    boolean remove(String code);

    List<AdaptiveSweepGroup> list();
}
