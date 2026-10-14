package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps sweep manifests by code. */
public interface SweepManifestStore {
    Optional<SweepManifest> find(String code);

    void save(SweepManifest item);

    boolean remove(String code);

    List<SweepManifest> list();
}
