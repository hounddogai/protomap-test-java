package com.acme.finance.closeops.elimination.window;

import java.util.List;
import java.util.Optional;

/** Keeps elimination exceptions by code. */
public interface EliminationExceptionStore {
    Optional<EliminationException> find(String code);

    void save(EliminationException item);

    boolean remove(String code);

    List<EliminationException> list();
}
