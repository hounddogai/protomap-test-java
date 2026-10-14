package com.acme.finance.taxops.nexus.threshold;

import java.util.List;
import java.util.Optional;

/** Keeps nexus thresholds by code. */
public interface NexusThresholdStore {
    Optional<NexusThreshold> find(String code);

    void save(NexusThreshold item);

    boolean remove(String code);

    List<NexusThreshold> list();
}
