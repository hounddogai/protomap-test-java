package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps lenient distribution manifests by code. */
public interface LenientDistributionManifestStore {
    Optional<LenientDistributionManifest> find(String code);

    void save(LenientDistributionManifest item);

    boolean remove(String code);

    List<LenientDistributionManifest> list();
}
