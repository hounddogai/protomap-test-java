package com.acme.finance.leasing.remeasurement.slot;

import java.util.List;
import java.util.Optional;

/** Keeps remeasurement slots by code. */
public interface RemeasurementSlotStore {
    Optional<RemeasurementSlot> find(String code);

    void save(RemeasurementSlot item);

    boolean remove(String code);

    List<RemeasurementSlot> list();
}
