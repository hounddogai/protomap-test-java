package com.acme.finance.cashmgmt.forecast.manifest;

import java.util.List;
import java.util.Optional;

/** Keeps rolling forecast drafts by code. */
public interface RollingForecastDraftStore {
    Optional<RollingForecastDraft> find(String code);

    void save(RollingForecastDraft item);

    boolean remove(String code);

    List<RollingForecastDraft> list();
}
