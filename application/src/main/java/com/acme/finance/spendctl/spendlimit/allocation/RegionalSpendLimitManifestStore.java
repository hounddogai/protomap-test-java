package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps regional spend limit manifests by code. */
public interface RegionalSpendLimitManifestStore {
    Optional<RegionalSpendLimitManifest> find(String code);

    void save(RegionalSpendLimitManifest item);

    boolean remove(String code);

    List<RegionalSpendLimitManifest> list();
}
