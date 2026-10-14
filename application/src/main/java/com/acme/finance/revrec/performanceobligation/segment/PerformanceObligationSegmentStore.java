package com.acme.finance.revrec.performanceobligation.segment;

import java.util.List;
import java.util.Optional;

/** Keeps performance obligation segments by code. */
public interface PerformanceObligationSegmentStore {
    Optional<PerformanceObligationSegment> find(String code);

    void save(PerformanceObligationSegment item);

    boolean remove(String code);

    List<PerformanceObligationSegment> list();
}
