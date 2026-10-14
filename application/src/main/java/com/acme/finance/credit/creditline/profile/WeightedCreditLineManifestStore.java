package com.acme.finance.credit.creditline.profile;

import java.util.List;
import java.util.Optional;

/** Keeps weighted credit line manifests by code. */
public interface WeightedCreditLineManifestStore {
    Optional<WeightedCreditLineManifest> find(String code);

    void save(WeightedCreditLineManifest item);

    boolean remove(String code);

    List<WeightedCreditLineManifest> list();
}
