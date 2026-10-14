package com.acme.finance.fpna.headcountplan.tier;

import java.util.List;
import java.util.Optional;

/** Keeps regional headcount plan manifests by code. */
public interface RegionalHeadcountPlanManifestStore {
    Optional<RegionalHeadcountPlanManifest> find(String code);

    void save(RegionalHeadcountPlanManifest item);

    boolean remove(String code);

    List<RegionalHeadcountPlanManifest> list();
}
