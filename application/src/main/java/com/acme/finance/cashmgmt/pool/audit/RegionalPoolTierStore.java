package com.acme.finance.cashmgmt.pool.audit;

import java.util.List;
import java.util.Optional;

/** Keeps regional pool tiers by code. */
public interface RegionalPoolTierStore {
    Optional<RegionalPoolTier> find(String code);

    void save(RegionalPoolTier item);

    boolean remove(String code);

    List<RegionalPoolTier> list();
}
