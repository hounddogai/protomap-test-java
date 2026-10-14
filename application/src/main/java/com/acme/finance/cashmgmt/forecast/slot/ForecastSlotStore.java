package com.acme.finance.cashmgmt.forecast.slot;

import java.util.List;
import java.util.Optional;

/** Keeps forecast slots by code. */
public interface ForecastSlotStore {
    Optional<ForecastSlot> find(String code);

    void save(ForecastSlot item);

    boolean remove(String code);

    List<ForecastSlot> list();
}
