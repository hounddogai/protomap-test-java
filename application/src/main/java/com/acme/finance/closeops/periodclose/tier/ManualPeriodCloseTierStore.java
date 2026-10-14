package com.acme.finance.closeops.periodclose.tier;

import java.util.List;
import java.util.Optional;

/** Keeps manual period close tiers by code. */
public interface ManualPeriodCloseTierStore {
    Optional<ManualPeriodCloseTier> find(String code);

    void save(ManualPeriodCloseTier item);

    boolean remove(String code);

    List<ManualPeriodCloseTier> list();
}
