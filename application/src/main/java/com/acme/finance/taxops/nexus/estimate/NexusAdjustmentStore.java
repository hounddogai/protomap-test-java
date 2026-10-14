package com.acme.finance.taxops.nexus.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps nexus adjustments by code. */
public interface NexusAdjustmentStore {
    Optional<NexusAdjustment> find(String code);

    void save(NexusAdjustment item);

    boolean remove(String code);

    List<NexusAdjustment> list();
}
