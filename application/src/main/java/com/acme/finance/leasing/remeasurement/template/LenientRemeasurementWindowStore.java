package com.acme.finance.leasing.remeasurement.template;

import java.util.List;
import java.util.Optional;

/** Keeps lenient remeasurement windows by code. */
public interface LenientRemeasurementWindowStore {
    Optional<LenientRemeasurementWindow> find(String code);

    void save(LenientRemeasurementWindow item);

    boolean remove(String code);

    List<LenientRemeasurementWindow> list();
}
