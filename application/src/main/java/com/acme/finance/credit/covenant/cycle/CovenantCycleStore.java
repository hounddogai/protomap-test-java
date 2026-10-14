package com.acme.finance.credit.covenant.cycle;

import java.util.List;
import java.util.Optional;

/** Keeps covenant cycles by code. */
public interface CovenantCycleStore {
    Optional<CovenantCycle> find(String code);

    void save(CovenantCycle item);

    boolean remove(String code);

    List<CovenantCycle> list();
}
