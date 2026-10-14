package com.acme.finance.cashmgmt.sweep.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps seasonal sweep groups by code. */
public interface SeasonalSweepGroupStore {
    Optional<SeasonalSweepGroup> find(String code);

    void save(SeasonalSweepGroup item);

    boolean remove(String code);

    List<SeasonalSweepGroup> list();
}
