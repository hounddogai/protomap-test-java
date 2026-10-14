package com.acme.finance.fpna.headcountplan.batch;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive headcount plan batches by code. */
public interface AdaptiveHeadcountPlanBatchStore {
    Optional<AdaptiveHeadcountPlanBatch> find(String code);

    void save(AdaptiveHeadcountPlanBatch item);

    boolean remove(String code);

    List<AdaptiveHeadcountPlanBatch> list();
}
