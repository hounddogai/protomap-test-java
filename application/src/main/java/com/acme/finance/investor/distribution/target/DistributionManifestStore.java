package com.acme.finance.investor.distribution.target;

import java.util.List;
import java.util.Optional;

/** Keeps distribution manifests by code. */
public interface DistributionManifestStore {
    Optional<DistributionManifest> find(String code);

    void save(DistributionManifest item);

    boolean remove(String code);

    List<DistributionManifest> list();
}
