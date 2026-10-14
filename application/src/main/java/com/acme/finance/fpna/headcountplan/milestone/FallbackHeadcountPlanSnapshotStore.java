package com.acme.finance.fpna.headcountplan.milestone;

import java.util.List;
import java.util.Optional;

/** Keeps fallback headcount plan snapshots by code. */
public interface FallbackHeadcountPlanSnapshotStore {
    Optional<FallbackHeadcountPlanSnapshot> find(String code);

    void save(FallbackHeadcountPlanSnapshot item);

    boolean remove(String code);

    List<FallbackHeadcountPlanSnapshot> list();
}
