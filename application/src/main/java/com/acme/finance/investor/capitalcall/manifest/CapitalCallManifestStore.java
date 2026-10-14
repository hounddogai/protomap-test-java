package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps capital call manifests by code. */
public interface CapitalCallManifestStore {
    Optional<CapitalCallManifest> find(String code);

    void save(CapitalCallManifest item);

    boolean remove(String code);

    List<CapitalCallManifest> list();
}
