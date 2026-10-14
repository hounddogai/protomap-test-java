package com.acme.finance.closeops.elimination.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps fallback elimination manifests by code. */
public interface FallbackEliminationManifestStore {
    Optional<FallbackEliminationManifest> find(String code);

    void save(FallbackEliminationManifest item);

    boolean remove(String code);

    List<FallbackEliminationManifest> list();
}
