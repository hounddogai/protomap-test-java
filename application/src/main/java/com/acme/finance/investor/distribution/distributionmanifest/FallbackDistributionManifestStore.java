package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.List;
import java.util.Optional;

/** Keeps fallback distribution manifests by code. */
public interface FallbackDistributionManifestStore {
    Optional<FallbackDistributionManifest> find(String code);

    void save(FallbackDistributionManifest item);

    boolean remove(String code);

    List<FallbackDistributionManifest> list();
}
