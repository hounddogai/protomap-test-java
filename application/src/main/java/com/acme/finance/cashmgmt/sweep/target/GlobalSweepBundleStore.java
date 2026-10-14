package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;
import java.util.Optional;

/** Keeps global sweep bundles by code. */
public interface GlobalSweepBundleStore {
    Optional<GlobalSweepBundle> find(String code);

    void save(GlobalSweepBundle item);

    boolean remove(String code);

    List<GlobalSweepBundle> list();
}
