package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps regional exposure snapshots by code. */
public interface RegionalExposureSnapshotStore {
    Optional<RegionalExposureSnapshot> find(String code);

    void save(RegionalExposureSnapshot item);

    boolean remove(String code);

    List<RegionalExposureSnapshot> list();
}
