package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled exposure snapshots by code. */
public interface ScheduledExposureSnapshotStore {
    Optional<ScheduledExposureSnapshot> find(String code);

    void save(ScheduledExposureSnapshot item);

    boolean remove(String code);

    List<ScheduledExposureSnapshot> list();
}
