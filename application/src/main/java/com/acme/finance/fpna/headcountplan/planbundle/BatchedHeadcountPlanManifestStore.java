package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.List;
import java.util.Optional;

/** Keeps batched headcount plan manifests by code. */
public interface BatchedHeadcountPlanManifestStore {
    Optional<BatchedHeadcountPlanManifest> find(String code);

    void save(BatchedHeadcountPlanManifest item);

    boolean remove(String code);

    List<BatchedHeadcountPlanManifest> list();
}
