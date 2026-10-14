package com.acme.finance.fpna.headcountplan.template;

import java.util.List;
import java.util.Optional;

/** Keeps batched headcount plan preferences by code. */
public interface BatchedHeadcountPlanPreferenceStore {
    Optional<BatchedHeadcountPlanPreference> find(String code);

    void save(BatchedHeadcountPlanPreference item);

    boolean remove(String code);

    List<BatchedHeadcountPlanPreference> list();
}
