package com.acme.finance.fpna.planversion.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps plan version records by code. */
public interface PlanVersionRecordStore {
    Optional<PlanVersionRecord> find(String code);

    void save(PlanVersionRecord item);

    boolean remove(String code);

    List<PlanVersionRecord> list();
}
