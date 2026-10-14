package com.acme.finance.fpna.headcountplan.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps regional headcount plan items by code. */
public interface RegionalHeadcountPlanItemStore {
    Optional<RegionalHeadcountPlanItem> find(String code);

    void save(RegionalHeadcountPlanItem item);

    boolean remove(String code);

    List<RegionalHeadcountPlanItem> list();
}
