package com.acme.finance.closeops.elimination.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps elimination manifests by code. */
public interface EliminationManifestStore {
    Optional<EliminationManifest> find(String code);

    void save(EliminationManifest item);

    boolean remove(String code);

    List<EliminationManifest> list();
}
