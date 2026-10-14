package com.acme.finance.taxops.taxreturn.group;

import java.util.List;
import java.util.Optional;

/** Keeps tax return manifests by code. */
public interface TaxReturnManifestStore {
    Optional<TaxReturnManifest> find(String code);

    void save(TaxReturnManifest item);

    boolean remove(String code);

    List<TaxReturnManifest> list();
}
