package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan slots by code. */
public interface HeadcountPlanSlotStore {
    Optional<HeadcountPlanSlot> find(String code);

    void save(HeadcountPlanSlot item);

    boolean remove(String code);

    List<HeadcountPlanSlot> list();
}
