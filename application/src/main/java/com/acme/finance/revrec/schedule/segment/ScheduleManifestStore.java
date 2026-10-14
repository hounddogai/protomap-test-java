package com.acme.finance.revrec.schedule.segment;

import java.util.List;
import java.util.Optional;

/** Keeps schedule manifests by code. */
public interface ScheduleManifestStore {
    Optional<ScheduleManifest> find(String code);

    void save(ScheduleManifest item);

    boolean remove(String code);

    List<ScheduleManifest> list();
}
