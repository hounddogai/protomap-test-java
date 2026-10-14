package com.acme.finance.credit.exposure.segment;

import java.util.List;
import java.util.Optional;

/** Keeps exposure slots by code. */
public interface ExposureSlotStore {
    Optional<ExposureSlot> find(String code);

    void save(ExposureSlot item);

    boolean remove(String code);

    List<ExposureSlot> list();
}
