package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement drafts by code. */
public interface RemeasurementDraftStore {
    Optional<RemeasurementDraft> find(String code);

    void save(RemeasurementDraft item);

    boolean remove(String code);

    List<RemeasurementDraft> list();
}
