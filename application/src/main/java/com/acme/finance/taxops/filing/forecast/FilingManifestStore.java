package com.acme.finance.taxops.filing.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps filing manifests by code. */
public interface FilingManifestStore {
    Optional<FilingManifest> find(String code);

    void save(FilingManifest item);

    boolean remove(String code);

    List<FilingManifest> list();
}
