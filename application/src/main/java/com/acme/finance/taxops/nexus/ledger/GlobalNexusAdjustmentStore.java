package com.acme.finance.taxops.nexus.ledger;

import java.util.List;
import java.util.Optional;

/** Keeps global nexus adjustments by code. */
public interface GlobalNexusAdjustmentStore {
    Optional<GlobalNexusAdjustment> find(String code);

    void save(GlobalNexusAdjustment item);

    boolean remove(String code);

    List<GlobalNexusAdjustment> list();
}
