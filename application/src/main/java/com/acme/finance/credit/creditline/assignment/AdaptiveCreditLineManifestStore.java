package com.acme.finance.credit.creditline.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive credit line manifests by code. */
public interface AdaptiveCreditLineManifestStore {
    Optional<AdaptiveCreditLineManifest> find(String code);

    void save(AdaptiveCreditLineManifest item);

    boolean remove(String code);

    List<AdaptiveCreditLineManifest> list();
}
