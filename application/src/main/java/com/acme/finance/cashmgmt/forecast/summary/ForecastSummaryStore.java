package com.acme.finance.cashmgmt.forecast.summary;

import java.util.List;
import java.util.Optional;

/** Keeps forecast summaries by code. */
public interface ForecastSummaryStore {
    Optional<ForecastSummary> find(String code);

    void save(ForecastSummary item);

    boolean remove(String code);

    List<ForecastSummary> list();
}
