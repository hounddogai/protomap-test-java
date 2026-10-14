package com.acme.finance.cashmgmt.cashposition.forecast;

import java.util.List;
import java.util.Optional;

/** Keeps cash position tiers by code. */
public interface CashPositionTierStore {
    Optional<CashPositionTier> find(String code);

    void save(CashPositionTier item);

    boolean remove(String code);

    List<CashPositionTier> list();
}
