package com.acme.finance.investor.distribution.slot;

import java.util.List;
import java.util.Optional;

/** Keeps distribution slots by code. */
public interface DistributionSlotStore {
    Optional<DistributionSlot> find(String code);

    void save(DistributionSlot item);

    boolean remove(String code);

    List<DistributionSlot> list();
}
