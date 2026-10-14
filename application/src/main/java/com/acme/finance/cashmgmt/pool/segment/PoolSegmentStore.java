package com.acme.finance.cashmgmt.pool.segment;

import java.util.List;
import java.util.Optional;

/** Keeps pool segments by code. */
public interface PoolSegmentStore {
    Optional<PoolSegment> find(String code);

    void save(PoolSegment item);

    boolean remove(String code);

    List<PoolSegment> list();
}
