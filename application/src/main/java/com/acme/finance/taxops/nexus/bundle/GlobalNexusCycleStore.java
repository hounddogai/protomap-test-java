package com.acme.finance.taxops.nexus.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps global nexus cycles by code. */
public interface GlobalNexusCycleStore {
    Optional<GlobalNexusCycle> find(String code);

    void save(GlobalNexusCycle item);

    boolean remove(String code);

    List<GlobalNexusCycle> list();
}
