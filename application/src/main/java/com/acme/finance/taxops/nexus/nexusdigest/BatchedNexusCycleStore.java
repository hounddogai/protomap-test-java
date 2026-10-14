package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.List;
import java.util.Optional;

/** Keeps batched nexus cycles by code. */
public interface BatchedNexusCycleStore {
    Optional<BatchedNexusCycle> find(String code);

    void save(BatchedNexusCycle item);

    boolean remove(String code);

    List<BatchedNexusCycle> list();
}
