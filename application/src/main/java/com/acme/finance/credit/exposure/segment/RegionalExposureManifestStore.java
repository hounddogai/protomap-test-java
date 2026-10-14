package com.acme.finance.credit.exposure.segment;

import java.util.List;
import java.util.Optional;

/** Keeps regional exposure manifests by code. */
public interface RegionalExposureManifestStore {
    Optional<RegionalExposureManifest> find(String code);

    void save(RegionalExposureManifest item);

    boolean remove(String code);

    List<RegionalExposureManifest> list();
}
