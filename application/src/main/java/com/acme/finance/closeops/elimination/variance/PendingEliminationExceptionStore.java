package com.acme.finance.closeops.elimination.variance;

import java.util.List;
import java.util.Optional;

/** Keeps pending elimination exceptions by code. */
public interface PendingEliminationExceptionStore {
    Optional<PendingEliminationException> find(String code);

    void save(PendingEliminationException item);

    boolean remove(String code);

    List<PendingEliminationException> list();
}
