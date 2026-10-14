package com.acme.finance.credit.exposure.variance;

import java.util.List;
import java.util.Optional;

/** Keeps capped exposure records by code. */
public interface CappedExposureRecordStore {
    Optional<CappedExposureRecord> find(String code);

    void save(CappedExposureRecord item);

    boolean remove(String code);

    List<CappedExposureRecord> list();
}
