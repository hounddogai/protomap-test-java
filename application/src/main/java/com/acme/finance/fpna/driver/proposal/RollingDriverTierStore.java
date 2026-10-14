package com.acme.finance.fpna.driver.proposal;

import java.util.List;
import java.util.Optional;

/** Keeps rolling driver tiers by code. */
public interface RollingDriverTierStore {
    Optional<RollingDriverTier> find(String code);

    void save(RollingDriverTier item);

    boolean remove(String code);

    List<RollingDriverTier> list();
}
