package com.acme.finance.taxops.nexus.plan;

import java.util.List;
import java.util.Optional;

/** Keeps nexus mappings by code. */
public interface NexusMappingStore {
    Optional<NexusMapping> find(String code);

    void save(NexusMapping item);

    boolean remove(String code);

    List<NexusMapping> list();
}
