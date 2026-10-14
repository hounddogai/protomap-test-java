package com.acme.finance.fpna.headcountplan.draft;

import java.util.List;
import java.util.Optional;

/** Keeps regional headcount plan groups by code. */
public interface RegionalHeadcountPlanGroupStore {
    Optional<RegionalHeadcountPlanGroup> find(String code);

    void save(RegionalHeadcountPlanGroup item);

    boolean remove(String code);

    List<RegionalHeadcountPlanGroup> list();
}
