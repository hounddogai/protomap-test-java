package com.acme.finance.leasing.remeasurement.slot;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement reviews by code. */
public interface RemeasurementReviewStore {
    Optional<RemeasurementReview> find(String code);

    void save(RemeasurementReview item);

    boolean remove(String code);

    List<RemeasurementReview> list();
}
