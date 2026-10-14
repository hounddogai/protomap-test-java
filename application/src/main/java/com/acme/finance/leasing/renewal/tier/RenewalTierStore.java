package com.acme.finance.leasing.renewal.tier;

import java.util.List;
import java.util.Optional;

/** Keeps renewal tiers by code. */
public interface RenewalTierStore {
    Optional<RenewalTier> find(String code);

    void save(RenewalTier item);

    boolean remove(String code);

    List<RenewalTier> list();
}
