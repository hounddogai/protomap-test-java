package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan records by code. */
public interface HeadcountPlanRecordStore {
    Optional<HeadcountPlanRecord> find(String code);

    void save(HeadcountPlanRecord item);

    boolean remove(String code);

    List<HeadcountPlanRecord> list();
}
