package com.acme.finance.credit.exposure.variance;

import java.util.List;
import java.util.Optional;

/** Keeps exposure variances by code. */
public interface ExposureVarianceStore {
    Optional<ExposureVariance> find(String code);

    void save(ExposureVariance item);

    boolean remove(String code);

    List<ExposureVariance> list();
}
