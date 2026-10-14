package com.acme.finance.taxops.nexus.entry;

import java.util.List;
import java.util.Optional;

/** Keeps nexus requests by code. */
public interface NexusRequestStore {
    Optional<NexusRequest> find(String code);

    void save(NexusRequest item);

    boolean remove(String code);

    List<NexusRequest> list();
}
