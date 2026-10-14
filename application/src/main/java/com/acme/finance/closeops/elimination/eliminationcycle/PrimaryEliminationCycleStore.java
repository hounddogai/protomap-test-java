package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps primary elimination cycles by code. */
public interface PrimaryEliminationCycleStore {
    Optional<PrimaryEliminationCycle> find(String code);

    void save(PrimaryEliminationCycle item);

    boolean remove(String code);

    List<PrimaryEliminationCycle> list();
}
