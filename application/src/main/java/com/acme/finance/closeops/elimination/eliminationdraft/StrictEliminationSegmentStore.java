package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.List;
import java.util.Optional;

/** Keeps strict elimination segments by code. */
public interface StrictEliminationSegmentStore {
    Optional<StrictEliminationSegment> find(String code);

    void save(StrictEliminationSegment item);

    boolean remove(String code);

    List<StrictEliminationSegment> list();
}
