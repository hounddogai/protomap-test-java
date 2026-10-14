package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;
import java.util.Optional;

/** Keeps sweep targets by code. */
public interface SweepTargetStore {
    Optional<SweepTarget> find(String code);

    void save(SweepTarget item);

    boolean remove(String code);

    List<SweepTarget> list();
}
