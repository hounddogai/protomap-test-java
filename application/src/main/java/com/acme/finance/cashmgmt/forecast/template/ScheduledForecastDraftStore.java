package com.acme.finance.cashmgmt.forecast.template;

import java.util.List;
import java.util.Optional;

/** Keeps scheduled forecast drafts by code. */
public interface ScheduledForecastDraftStore {
    Optional<ScheduledForecastDraft> find(String code);

    void save(ScheduledForecastDraft item);

    boolean remove(String code);

    List<ScheduledForecastDraft> list();
}
