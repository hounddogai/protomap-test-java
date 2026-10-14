package com.acme.finance.spendctl.purchasecard.tier;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card tiers by code. */
public interface PurchaseCardTierStore {
    Optional<PurchaseCardTier> find(String code);

    void save(PurchaseCardTier item);

    boolean remove(String code);

    List<PurchaseCardTier> list();
}
