package com.acme.finance.closeops.elimination.window;

import java.util.List;
import java.util.Optional;

/** Keeps elimination targets by code. */
public interface EliminationTargetStore {
    Optional<EliminationTarget> find(String code);

    void save(EliminationTarget item);

    boolean remove(String code);

    List<EliminationTarget> list();
}
