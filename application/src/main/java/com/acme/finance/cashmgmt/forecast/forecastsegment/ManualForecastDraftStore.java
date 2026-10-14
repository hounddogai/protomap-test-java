package com.acme.finance.cashmgmt.forecast.forecastsegment;

import java.util.List;
import java.util.Optional;

/** Keeps manual forecast drafts by code. */
public interface ManualForecastDraftStore {
    Optional<ManualForecastDraft> find(String code);

    void save(ManualForecastDraft item);

    boolean remove(String code);

    List<ManualForecastDraft> list();
}
