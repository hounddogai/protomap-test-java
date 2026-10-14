package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal nexus estimates by code. */
public interface SeasonalNexusEstimateStore {
    Optional<SeasonalNexusEstimate> find(String code);

    void save(SeasonalNexusEstimate item);

    boolean remove(String code);

    List<SeasonalNexusEstimate> list();
}
