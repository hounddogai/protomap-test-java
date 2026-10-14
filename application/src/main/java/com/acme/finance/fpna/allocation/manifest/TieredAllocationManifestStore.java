package com.acme.finance.fpna.allocation.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps tiered allocation manifests by code. */
public interface TieredAllocationManifestStore {
    Optional<TieredAllocationManifest> find(String code);

    void save(TieredAllocationManifest item);

    boolean remove(String code);

    List<TieredAllocationManifest> list();
}
