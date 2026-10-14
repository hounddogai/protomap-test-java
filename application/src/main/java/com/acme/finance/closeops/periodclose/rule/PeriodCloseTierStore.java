package com.acme.finance.closeops.periodclose.rule;

import java.util.List;
import java.util.Optional;

/** Keeps period close tiers by code. */
public interface PeriodCloseTierStore {
    Optional<PeriodCloseTier> find(String code);

    void save(PeriodCloseTier item);

    boolean remove(String code);

    List<PeriodCloseTier> list();
}
