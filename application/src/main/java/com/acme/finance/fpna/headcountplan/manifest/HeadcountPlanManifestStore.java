package com.acme.finance.fpna.headcountplan.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan manifests by code. */
public interface HeadcountPlanManifestStore {
    Optional<HeadcountPlanManifest> find(String code);

    void save(HeadcountPlanManifest item);

    boolean remove(String code);

    List<HeadcountPlanManifest> list();
}
