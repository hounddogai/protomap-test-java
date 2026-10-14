package com.acme.finance.revrec.schedule.schedulebatch;

import java.util.List;
import java.util.Optional;

/** Keeps legacy schedule manifests by code. */
public interface LegacyScheduleManifestStore {
    Optional<LegacyScheduleManifest> find(String code);

    void save(LegacyScheduleManifest item);

    boolean remove(String code);

    List<LegacyScheduleManifest> list();
}
