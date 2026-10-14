package com.acme.finance.taxops.nexus.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps nexus summaries by code. */
public interface NexusSummaryStore {
    Optional<NexusSummary> find(String code);

    void save(NexusSummary item);

    boolean remove(String code);

    List<NexusSummary> list();
}
