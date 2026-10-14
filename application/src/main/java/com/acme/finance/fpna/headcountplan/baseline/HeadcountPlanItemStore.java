package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan items by code. */
public interface HeadcountPlanItemStore {
    Optional<HeadcountPlanItem> find(String code);

    void save(HeadcountPlanItem item);

    boolean remove(String code);

    List<HeadcountPlanItem> list();
}
