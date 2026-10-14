package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps spend limit manifests by code. */
public interface SpendLimitManifestStore {
    Optional<SpendLimitManifest> find(String code);

    void save(SpendLimitManifest item);

    boolean remove(String code);

    List<SpendLimitManifest> list();
}
