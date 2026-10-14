package com.acme.finance.closeops.elimination.policy;

import java.util.List;
import java.util.Optional;

/** Keeps elimination requests by code. */
public interface EliminationRequestStore {
    Optional<EliminationRequest> find(String code);

    void save(EliminationRequest item);

    boolean remove(String code);

    List<EliminationRequest> list();
}
