package com.acme.finance.fpna.variance.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps rolling variance records by code. */
public interface RollingVarianceRecordStore {
    Optional<RollingVarianceRecord> find(String code);

    void save(RollingVarianceRecord item);

    boolean remove(String code);

    List<RollingVarianceRecord> list();
}
