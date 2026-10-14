package com.acme.finance.fpna.driver.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps pending driver manifests by code. */
public interface PendingDriverManifestStore {
    Optional<PendingDriverManifest> find(String code);

    void save(PendingDriverManifest item);

    boolean remove(String code);

    List<PendingDriverManifest> list();
}
