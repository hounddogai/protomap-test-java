package com.acme.finance.cashmgmt.cashposition.positionquota;

import java.util.List;
import java.util.Optional;

/** Keeps tiered cash position manifests by code. */
public interface TieredCashPositionManifestStore {
    Optional<TieredCashPositionManifest> find(String code);

    void save(TieredCashPositionManifest item);

    boolean remove(String code);

    List<TieredCashPositionManifest> list();
}
