package com.acme.finance.credit.collateral.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps collateral manifests by code. */
public interface CollateralManifestStore {
    Optional<CollateralManifest> find(String code);

    void save(CollateralManifest item);

    boolean remove(String code);

    List<CollateralManifest> list();
}
