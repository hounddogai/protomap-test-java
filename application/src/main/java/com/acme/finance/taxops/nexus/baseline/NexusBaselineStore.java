package com.acme.finance.taxops.nexus.baseline;

import java.util.List;
import java.util.Optional;

/** Keeps nexus baselines by code. */
public interface NexusBaselineStore {
    Optional<NexusBaseline> find(String code);

    void save(NexusBaseline item);

    boolean remove(String code);

    List<NexusBaseline> list();
}
