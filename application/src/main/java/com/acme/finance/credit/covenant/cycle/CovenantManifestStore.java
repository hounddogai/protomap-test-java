package com.acme.finance.credit.covenant.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps covenant manifests by code. */
public interface CovenantManifestStore {
    Optional<CovenantManifest> find(String code);

    void save(CovenantManifest item);

    boolean remove(String code);

    List<CovenantManifest> list();
}
