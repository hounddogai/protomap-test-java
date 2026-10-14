package com.acme.finance.cashmgmt.pool.score;

import java.util.List;
import java.util.Optional;

/** Keeps pool manifests by code. */
public interface PoolManifestStore {
    Optional<PoolManifest> find(String code);

    void save(PoolManifest item);

    boolean remove(String code);

    List<PoolManifest> list();
}
