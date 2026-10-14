package com.acme.finance.taxops.nexus.schedule;

import java.util.List;
import java.util.Optional;

/** Keeps nexus batches by code. */
public interface NexusBatchStore {
    Optional<NexusBatch> find(String code);

    void save(NexusBatch item);

    boolean remove(String code);

    List<NexusBatch> list();
}
