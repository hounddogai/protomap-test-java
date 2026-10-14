package com.acme.finance.closeops.elimination.slot;

import java.util.List;
import java.util.Optional;

/** Keeps strict elimination targets by code. */
public interface StrictEliminationTargetStore {
    Optional<StrictEliminationTarget> find(String code);

    void save(StrictEliminationTarget item);

    boolean remove(String code);

    List<StrictEliminationTarget> list();
}
