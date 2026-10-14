package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.List;
import java.util.Optional;

/** Keeps elimination tiers by code. */
public interface EliminationTierStore {
    Optional<EliminationTier> find(String code);

    void save(EliminationTier item);

    boolean remove(String code);

    List<EliminationTier> list();
}
