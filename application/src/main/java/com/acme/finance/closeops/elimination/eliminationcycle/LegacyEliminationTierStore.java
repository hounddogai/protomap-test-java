package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.List;
import java.util.Optional;

/** Keeps legacy elimination tiers by code. */
public interface LegacyEliminationTierStore {
    Optional<LegacyEliminationTier> find(String code);

    void save(LegacyEliminationTier item);

    boolean remove(String code);

    List<LegacyEliminationTier> list();
}
