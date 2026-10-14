package com.acme.finance.fpna.headcountplan.target;

import java.util.List;
import java.util.Optional;

/** Keeps fallback headcount plan slots by code. */
public interface FallbackHeadcountPlanSlotStore {
    Optional<FallbackHeadcountPlanSlot> find(String code);

    void save(FallbackHeadcountPlanSlot item);

    boolean remove(String code);

    List<FallbackHeadcountPlanSlot> list();
}
