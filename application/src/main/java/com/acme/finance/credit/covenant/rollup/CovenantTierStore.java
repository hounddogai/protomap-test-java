package com.acme.finance.credit.covenant.rollup;

import java.util.List;
import java.util.Optional;

/** Keeps covenant tiers by code. */
public interface CovenantTierStore {
    Optional<CovenantTier> find(String code);

    void save(CovenantTier item);

    boolean remove(String code);

    List<CovenantTier> list();
}
