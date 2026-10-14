package com.acme.finance.cashmgmt.sweep.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps fallback sweep overrides by code. */
public interface FallbackSweepOverrideStore {
    Optional<FallbackSweepOverride> find(String code);

    void save(FallbackSweepOverride item);

    boolean remove(String code);

    List<FallbackSweepOverride> list();
}
