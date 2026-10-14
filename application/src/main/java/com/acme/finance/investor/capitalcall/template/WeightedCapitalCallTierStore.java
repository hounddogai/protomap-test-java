package com.acme.finance.investor.capitalcall.template;

import java.util.List;
import java.util.Optional;

/** Keeps weighted capital call tiers by code. */
public interface WeightedCapitalCallTierStore {
    Optional<WeightedCapitalCallTier> find(String code);

    void save(WeightedCapitalCallTier item);

    boolean remove(String code);

    List<WeightedCapitalCallTier> list();
}
