package com.acme.finance.closeops.elimination.window;

import java.util.List;
import java.util.Optional;

/** Keeps elimination windows by code. */
public interface EliminationWindowStore {
    Optional<EliminationWindow> find(String code);

    void save(EliminationWindow item);

    boolean remove(String code);

    List<EliminationWindow> list();
}
