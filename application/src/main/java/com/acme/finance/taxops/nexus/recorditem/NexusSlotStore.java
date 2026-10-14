package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps nexus slots by code. */
public interface NexusSlotStore {
    Optional<NexusSlot> find(String code);

    void save(NexusSlot item);

    boolean remove(String code);

    List<NexusSlot> list();
}
