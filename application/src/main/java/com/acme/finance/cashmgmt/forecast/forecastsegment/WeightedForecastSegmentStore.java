package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;
import java.util.Optional;

/** Keeps weighted forecast segments by code. */
public interface WeightedForecastSegmentStore {
    Optional<WeightedForecastSegment> find(String code);

    void save(WeightedForecastSegment item);

    boolean remove(String code);

    List<WeightedForecastSegment> list();
}
