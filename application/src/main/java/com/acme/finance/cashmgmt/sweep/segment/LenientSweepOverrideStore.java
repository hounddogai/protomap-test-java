package com.acme.finance.cashmgmt.sweep.segment;

import java.util.List;
import java.util.Optional;

/** Keeps lenient sweep overrides by code. */
public interface LenientSweepOverrideStore {
    Optional<LenientSweepOverride> find(String code);

    void save(LenientSweepOverride item);

    boolean remove(String code);

    List<LenientSweepOverride> list();
}
