package com.acme.finance.cashmgmt.forecast.slot;

import java.util.List;
import java.util.Optional;

/** Keeps pending forecast slots by code. */
public interface PendingForecastSlotStore {
    Optional<PendingForecastSlot> find(String code);

    void save(PendingForecastSlot item);

    boolean remove(String code);

    List<PendingForecastSlot> list();
}
