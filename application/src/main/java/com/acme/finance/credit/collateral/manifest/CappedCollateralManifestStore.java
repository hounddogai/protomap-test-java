package com.acme.finance.credit.collateral.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps capped collateral manifests by code. */
public interface CappedCollateralManifestStore {
    Optional<CappedCollateralManifest> find(String code);

    void save(CappedCollateralManifest item);

    boolean remove(String code);

    List<CappedCollateralManifest> list();
}
