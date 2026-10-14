package com.acme.finance.fpna.allocation.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps allocation manifests by code. */
public interface AllocationManifestStore {
    Optional<AllocationManifest> find(String code);

    void save(AllocationManifest item);

    boolean remove(String code);

    List<AllocationManifest> list();
}
