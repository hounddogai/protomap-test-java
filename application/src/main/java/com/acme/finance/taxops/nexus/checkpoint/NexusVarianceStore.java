package com.acme.finance.taxops.nexus.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps nexus variances by code. */
public interface NexusVarianceStore {
    Optional<NexusVariance> find(String code);

    void save(NexusVariance item);

    boolean remove(String code);

    List<NexusVariance> list();
}
