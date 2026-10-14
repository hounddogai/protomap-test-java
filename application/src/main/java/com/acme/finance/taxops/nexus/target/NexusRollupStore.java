package com.acme.finance.taxops.nexus.target;

import java.util.List;
import java.util.Optional;

/** Keeps nexus rollups by code. */
public interface NexusRollupStore {
    Optional<NexusRollup> find(String code);

    void save(NexusRollup item);

    boolean remove(String code);

    List<NexusRollup> list();
}
