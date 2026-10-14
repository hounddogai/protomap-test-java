package com.acme.finance.fpna.headcountplan.preference;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan batches by code. */
public interface HeadcountPlanBatchStore {
    Optional<HeadcountPlanBatch> find(String code);

    void save(HeadcountPlanBatch item);

    boolean remove(String code);

    List<HeadcountPlanBatch> list();
}
