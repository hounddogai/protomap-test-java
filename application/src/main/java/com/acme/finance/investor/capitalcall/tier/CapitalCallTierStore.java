package com.acme.finance.investor.capitalcall.tier;

import java.util.List;
import java.util.Optional;

/** Keeps capital call tiers by code. */
public interface CapitalCallTierStore {
    Optional<CapitalCallTier> find(String code);

    void save(CapitalCallTier item);

    boolean remove(String code);

    List<CapitalCallTier> list();
}
