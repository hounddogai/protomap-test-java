package com.acme.finance.fpna.headcountplan.target;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan rollups by code. */
public interface HeadcountPlanRollupStore {
    Optional<HeadcountPlanRollup> find(String code);

    void save(HeadcountPlanRollup item);

    boolean remove(String code);

    List<HeadcountPlanRollup> list();
}
