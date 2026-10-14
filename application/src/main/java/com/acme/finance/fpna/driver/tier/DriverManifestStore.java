package com.acme.finance.fpna.driver.tier;

import java.util.List;
import java.util.Optional;

/** Keeps driver manifests by code. */
public interface DriverManifestStore {
    Optional<DriverManifest> find(String code);

    void save(DriverManifest item);

    boolean remove(String code);

    List<DriverManifest> list();
}
