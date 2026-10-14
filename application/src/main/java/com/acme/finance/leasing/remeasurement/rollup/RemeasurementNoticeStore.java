package com.acme.finance.leasing.remeasurement.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement notices by code. */
public interface RemeasurementNoticeStore {
    Optional<RemeasurementNotice> find(String code);

    void save(RemeasurementNotice item);

    boolean remove(String code);

    List<RemeasurementNotice> list();
}
