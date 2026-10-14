package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps sweep bundles by code. */
public interface SweepBundleStore {
    Optional<SweepBundle> find(String code);

    void save(SweepBundle item);

    boolean remove(String code);

    List<SweepBundle> list();
}
