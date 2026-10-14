package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps pending exposure targets by code. */
public interface PendingExposureTargetStore {
    Optional<PendingExposureTarget> find(String code);

    void save(PendingExposureTarget item);

    boolean remove(String code);

    List<PendingExposureTarget> list();
}
