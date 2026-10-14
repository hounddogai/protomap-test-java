package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps sweep overrides by code. */
public interface SweepOverrideStore {
    Optional<SweepOverride> find(String code);

    void save(SweepOverride item);

    boolean remove(String code);

    List<SweepOverride> list();
}
