package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps headcount plan snapshots by code. */
public interface HeadcountPlanSnapshotStore {
    Optional<HeadcountPlanSnapshot> find(String code);

    void save(HeadcountPlanSnapshot item);

    boolean remove(String code);

    List<HeadcountPlanSnapshot> list();
}
