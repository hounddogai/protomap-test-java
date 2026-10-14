package com.acme.finance.fpna.variance.preference;

import java.util.List;
import java.util.Optional;

/** Keeps regional variance slots by code. */
public interface RegionalVarianceSlotStore {
    Optional<RegionalVarianceSlot> find(String code);

    void save(RegionalVarianceSlot item);

    boolean remove(String code);

    List<RegionalVarianceSlot> list();
}
