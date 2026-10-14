package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan variances by code. */
public interface HeadcountPlanVarianceStore {
    Optional<HeadcountPlanVariance> find(String code);

    void save(HeadcountPlanVariance item);

    boolean remove(String code);

    List<HeadcountPlanVariance> list();
}
