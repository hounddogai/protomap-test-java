package com.acme.finance.closeops.accrual.tier;

import java.util.List;
import java.util.Optional;

/** Keeps accrual tiers by code. */
public interface AccrualTierStore {
    Optional<AccrualTier> find(String code);

    void save(AccrualTier item);

    boolean remove(String code);

    List<AccrualTier> list();
}
