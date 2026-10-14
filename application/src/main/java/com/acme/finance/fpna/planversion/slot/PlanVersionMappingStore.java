package com.acme.finance.fpna.planversion.slot;

import java.util.List;
import java.util.Optional;

/** Keeps plan version mappings by code. */
public interface PlanVersionMappingStore {
    Optional<PlanVersionMapping> find(String code);

    void save(PlanVersionMapping item);

    boolean remove(String code);

    List<PlanVersionMapping> list();
}
