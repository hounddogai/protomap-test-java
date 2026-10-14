package com.acme.finance.taxops.nexus.estimate;

import java.util.List;
import java.util.Optional;

/** Keeps global nexus estimates by code. */
public interface GlobalNexusEstimateStore {
    Optional<GlobalNexusEstimate> find(String code);

    void save(GlobalNexusEstimate item);

    boolean remove(String code);

    List<GlobalNexusEstimate> list();
}
