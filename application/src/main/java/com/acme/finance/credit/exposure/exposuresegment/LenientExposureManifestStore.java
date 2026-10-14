package com.acme.finance.credit.exposure.exposuresegment;

import java.util.List;
import java.util.Optional;

/** Keeps lenient exposure manifests by code. */
public interface LenientExposureManifestStore {
    Optional<LenientExposureManifest> find(String code);

    void save(LenientExposureManifest item);

    boolean remove(String code);

    List<LenientExposureManifest> list();
}
