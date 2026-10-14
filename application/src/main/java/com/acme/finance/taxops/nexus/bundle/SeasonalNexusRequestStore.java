package com.acme.finance.taxops.nexus.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal nexus requests by code. */
public interface SeasonalNexusRequestStore {
    Optional<SeasonalNexusRequest> find(String code);

    void save(SeasonalNexusRequest item);

    boolean remove(String code);

    List<SeasonalNexusRequest> list();
}
