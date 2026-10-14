package com.acme.finance.credit.exposure.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps exposure rollups by code. */
public interface ExposureRollupStore {
    Optional<ExposureRollup> find(String code);

    void save(ExposureRollup item);

    boolean remove(String code);

    List<ExposureRollup> list();
}
