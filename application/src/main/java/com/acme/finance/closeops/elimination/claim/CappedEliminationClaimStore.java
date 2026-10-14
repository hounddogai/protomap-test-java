package com.acme.finance.closeops.elimination.claim;

import java.util.List;
import java.util.Optional;

/** Keeps capped elimination claims by code. */
public interface CappedEliminationClaimStore {
    Optional<CappedEliminationClaim> find(String code);

    void save(CappedEliminationClaim item);

    boolean remove(String code);

    List<CappedEliminationClaim> list();
}
