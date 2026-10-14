package com.acme.finance.cashmgmt.sweep.review;

import java.util.List;
import java.util.Optional;

/** Keeps sweep segments by code. */
public interface SweepSegmentStore {
    Optional<SweepSegment> find(String code);

    void save(SweepSegment item);

    boolean remove(String code);

    List<SweepSegment> list();
}
