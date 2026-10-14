package com.acme.finance.fpna.variance.variancemanifest;

import java.util.List;
import java.util.Optional;

/** Keeps fallback variance manifests by code. */
public interface FallbackVarianceManifestStore {
    Optional<FallbackVarianceManifest> find(String code);

    void save(FallbackVarianceManifest item);

    boolean remove(String code);

    List<FallbackVarianceManifest> list();
}
