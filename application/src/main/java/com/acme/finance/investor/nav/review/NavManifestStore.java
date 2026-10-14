package com.acme.finance.investor.nav.review;

import java.util.List;
import java.util.Optional;

/** Keeps nav manifests by code. */
public interface NavManifestStore {
    Optional<NavManifest> find(String code);

    void save(NavManifest item);

    boolean remove(String code);

    List<NavManifest> list();
}
