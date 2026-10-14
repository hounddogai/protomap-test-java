package com.acme.finance.cashmgmt.cashposition.agreement;

import java.util.List;
import java.util.Optional;

/** Keeps primary cash position manifests by code. */
public interface PrimaryCashPositionManifestStore {
    Optional<PrimaryCashPositionManifest> find(String code);

    void save(PrimaryCashPositionManifest item);

    boolean remove(String code);

    List<PrimaryCashPositionManifest> list();
}
