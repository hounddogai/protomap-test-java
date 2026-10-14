package com.acme.finance.credit.covenant.tier;

import java.util.List;
import java.util.Optional;

/** Keeps capped covenant cycles by code. */
public interface CappedCovenantCycleStore {
    Optional<CappedCovenantCycle> find(String code);

    void save(CappedCovenantCycle item);

    boolean remove(String code);

    List<CappedCovenantCycle> list();
}
