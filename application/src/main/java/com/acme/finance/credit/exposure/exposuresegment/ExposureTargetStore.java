package com.acme.finance.credit.exposure.exposuresegment;

import java.util.List;
import java.util.Optional;

/** Keeps exposure targets by code. */
public interface ExposureTargetStore {
    Optional<ExposureTarget> find(String code);

    void save(ExposureTarget item);

    boolean remove(String code);

    List<ExposureTarget> list();
}
