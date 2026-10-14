package com.acme.finance.closeops.elimination.claim;

import java.util.List;
import java.util.Optional;

/** Keeps strict elimination exceptions by code. */
public interface StrictEliminationExceptionStore {
    Optional<StrictEliminationException> find(String code);

    void save(StrictEliminationException item);

    boolean remove(String code);

    List<StrictEliminationException> list();
}
