package com.acme.finance.taxops.nexus.checkpoint;

import java.util.List;
import java.util.Optional;

/** Keeps tiered nexus estimates by code. */
public interface TieredNexusEstimateStore {
    Optional<TieredNexusEstimate> find(String code);

    void save(TieredNexusEstimate item);

    boolean remove(String code);

    List<TieredNexusEstimate> list();
}
