package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal performance obligation segments by code. */
public interface SeasonalPerformanceObligationSegmentStore {
    Optional<SeasonalPerformanceObligationSegment> find(String code);

    void save(SeasonalPerformanceObligationSegment item);

    boolean remove(String code);

    List<SeasonalPerformanceObligationSegment> list();
}
