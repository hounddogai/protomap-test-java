package com.acme.finance.leasing.remeasurement.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement audits by code. */
public interface RemeasurementAuditStore {
    Optional<RemeasurementAudit> find(String code);

    void save(RemeasurementAudit item);

    boolean remove(String code);

    List<RemeasurementAudit> list();
}
