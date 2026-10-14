package com.acme.finance.taxops.nexus.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal nexus cycles by code. */
public interface SeasonalNexusCycleStore {
    Optional<SeasonalNexusCycle> find(String code);

    void save(SeasonalNexusCycle item);

    boolean remove(String code);

    List<SeasonalNexusCycle> list();
}
