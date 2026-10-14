package com.acme.finance.cashmgmt.sweep.segment;

import java.util.List;
import java.util.Optional;

/** Keeps regional sweep segments by code. */
public interface RegionalSweepSegmentStore {
    Optional<RegionalSweepSegment> find(String code);

    void save(RegionalSweepSegment item);

    boolean remove(String code);

    List<RegionalSweepSegment> list();
}
