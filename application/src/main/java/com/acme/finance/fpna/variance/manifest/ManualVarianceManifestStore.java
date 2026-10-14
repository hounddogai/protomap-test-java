package com.acme.finance.fpna.variance.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps manual variance manifests by code. */
public interface ManualVarianceManifestStore {
    Optional<ManualVarianceManifest> find(String code);

    void save(ManualVarianceManifest item);

    boolean remove(String code);

    List<ManualVarianceManifest> list();
}
