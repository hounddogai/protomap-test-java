package com.acme.finance.credit.covenant.preference;

import java.util.List;
import java.util.Optional;

/** Keeps manual covenant tiers by code. */
public interface ManualCovenantTierStore {
    Optional<ManualCovenantTier> find(String code);

    void save(ManualCovenantTier item);

    boolean remove(String code);

    List<ManualCovenantTier> list();
}
