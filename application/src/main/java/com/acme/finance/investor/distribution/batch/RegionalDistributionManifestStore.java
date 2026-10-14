package com.acme.finance.investor.distribution.batch;

import java.util.List;
import java.util.Optional;

/** Keeps regional distribution manifests by code. */
public interface RegionalDistributionManifestStore {
    Optional<RegionalDistributionManifest> find(String code);

    void save(RegionalDistributionManifest item);

    boolean remove(String code);

    List<RegionalDistributionManifest> list();
}
