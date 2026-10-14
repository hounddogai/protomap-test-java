package com.acme.finance.cashmgmt.pool.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps legacy pool segments by code. */
public interface LegacyPoolSegmentStore {
    Optional<LegacyPoolSegment> find(String code);

    void save(LegacyPoolSegment item);

    boolean remove(String code);

    List<LegacyPoolSegment> list();
}
