package com.acme.finance.credit.covenant.recorditem;

import java.util.List;
import java.util.Optional;

/** Keeps rolling covenant cycles by code. */
public interface RollingCovenantCycleStore {
    Optional<RollingCovenantCycle> find(String code);

    void save(RollingCovenantCycle item);

    boolean remove(String code);

    List<RollingCovenantCycle> list();
}
