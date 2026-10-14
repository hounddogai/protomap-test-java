package com.acme.finance.cashmgmt.cashposition.target;

import java.util.List;
import java.util.Optional;

/** Keeps cash position manifests by code. */
public interface CashPositionManifestStore {
    Optional<CashPositionManifest> find(String code);

    void save(CashPositionManifest item);

    boolean remove(String code);

    List<CashPositionManifest> list();
}
