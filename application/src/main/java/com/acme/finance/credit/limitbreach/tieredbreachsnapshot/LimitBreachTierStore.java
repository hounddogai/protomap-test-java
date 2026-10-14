package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import java.util.List;
import java.util.Optional;

/** Keeps limit breach tiers by code. */
public interface LimitBreachTierStore {
    Optional<LimitBreachTier> find(String code);

    void save(LimitBreachTier item);

    boolean remove(String code);

    List<LimitBreachTier> list();
}
