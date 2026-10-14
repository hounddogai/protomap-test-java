package com.acme.finance.credit.exposure.exposuresnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps exposure adjustments by code. */
public interface ExposureAdjustmentStore {
    Optional<ExposureAdjustment> find(String code);

    void save(ExposureAdjustment item);

    boolean remove(String code);

    List<ExposureAdjustment> list();
}
