package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement assignments by code. */
public interface RemeasurementAssignmentStore {
    Optional<RemeasurementAssignment> find(String code);

    void save(RemeasurementAssignment item);

    boolean remove(String code);

    List<RemeasurementAssignment> list();
}
