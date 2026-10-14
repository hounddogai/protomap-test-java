package com.acme.finance.cashmgmt.forecast.segment;

import java.util.List;
import java.util.Optional;

/** Keeps forecast segments by code. */
public interface ForecastSegmentStore {
    Optional<ForecastSegment> find(String code);

    void save(ForecastSegment item);

    boolean remove(String code);

    List<ForecastSegment> list();
}
