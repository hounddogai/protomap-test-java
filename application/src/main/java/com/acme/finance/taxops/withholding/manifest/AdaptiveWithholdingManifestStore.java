package com.acme.finance.taxops.withholding.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive withholding manifests by code. */
public interface AdaptiveWithholdingManifestStore {
    Optional<AdaptiveWithholdingManifest> find(String code);

    void save(AdaptiveWithholdingManifest item);

    boolean remove(String code);

    List<AdaptiveWithholdingManifest> list();
}
