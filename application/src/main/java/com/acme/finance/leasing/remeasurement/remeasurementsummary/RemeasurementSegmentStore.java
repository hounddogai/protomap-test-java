package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement segments by code. */
public interface RemeasurementSegmentStore {
    Optional<RemeasurementSegment> find(String code);

    void save(RemeasurementSegment item);

    boolean remove(String code);

    List<RemeasurementSegment> list();
}
