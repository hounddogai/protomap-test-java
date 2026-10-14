package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.List;
import java.util.Optional;

/** Keeps elimination claims by code. */
public interface EliminationClaimStore {
    Optional<EliminationClaim> find(String code);

    void save(EliminationClaim item);

    boolean remove(String code);

    List<EliminationClaim> list();
}
