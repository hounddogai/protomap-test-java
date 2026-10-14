package com.acme.finance.credit.exposure.overrideitem;

import java.util.List;
import java.util.Optional;

/** Keeps pending exposure rollups by code. */
public interface PendingExposureRollupStore {
    Optional<PendingExposureRollup> find(String code);

    void save(PendingExposureRollup item);

    boolean remove(String code);

    List<PendingExposureRollup> list();
}
