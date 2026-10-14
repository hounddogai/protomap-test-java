package com.acme.finance.taxops.nexus.budget;

import java.util.List;
import java.util.Optional;

/** Keeps pending nexus manifests by code. */
public interface PendingNexusManifestStore {
    Optional<PendingNexusManifest> find(String code);

    void save(PendingNexusManifest item);

    boolean remove(String code);

    List<PendingNexusManifest> list();
}
