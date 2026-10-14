package com.acme.finance.credit.exposure.snapshot;

import java.util.List;
import java.util.Optional;

/** Keeps exposure snapshots by code. */
public interface ExposureSnapshotStore {
    Optional<ExposureSnapshot> find(String code);

    void save(ExposureSnapshot item);

    boolean remove(String code);

    List<ExposureSnapshot> list();
}
