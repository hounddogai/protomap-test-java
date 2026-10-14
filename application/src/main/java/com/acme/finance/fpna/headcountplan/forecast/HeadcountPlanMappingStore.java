package com.acme.finance.fpna.headcountplan.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan mappings by code. */
public interface HeadcountPlanMappingStore {
    Optional<HeadcountPlanMapping> find(String code);

    void save(HeadcountPlanMapping item);

    boolean remove(String code);

    List<HeadcountPlanMapping> list();
}
