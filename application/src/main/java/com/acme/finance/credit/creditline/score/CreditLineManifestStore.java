package com.acme.finance.credit.creditline.score;

import java.util.List;
import java.util.Optional;

/** Keeps credit line manifests by code. */
public interface CreditLineManifestStore {
    Optional<CreditLineManifest> find(String code);

    void save(CreditLineManifest item);

    boolean remove(String code);

    List<CreditLineManifest> list();
}
