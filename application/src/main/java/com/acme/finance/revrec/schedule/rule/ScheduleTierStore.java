package com.acme.finance.revrec.schedule.rule;

import java.util.List;
import java.util.Optional;

/** Keeps schedule tiers by code. */
public interface ScheduleTierStore {
    Optional<ScheduleTier> find(String code);

    void save(ScheduleTier item);

    boolean remove(String code);

    List<ScheduleTier> list();
}
