package com.acme.finance.fpna.variance.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps variance manifests by code. */
public interface VarianceManifestStore {
    Optional<VarianceManifest> find(String code);

    void save(VarianceManifest item);

    boolean remove(String code);

    List<VarianceManifest> list();
}
