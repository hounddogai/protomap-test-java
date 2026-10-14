package com.acme.finance.closeops.elimination.audit;

import java.util.List;
import java.util.Optional;

/** Keeps elimination groups by code. */
public interface EliminationGroupStore {
    Optional<EliminationGroup> find(String code);

    void save(EliminationGroup item);

    boolean remove(String code);

    List<EliminationGroup> list();
}
