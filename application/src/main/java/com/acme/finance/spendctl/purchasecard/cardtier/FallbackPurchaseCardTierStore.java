package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.List;
import java.util.Optional;

/** Keeps fallback purchase card tiers by code. */
public interface FallbackPurchaseCardTierStore {
    Optional<FallbackPurchaseCardTier> find(String code);

    void save(FallbackPurchaseCardTier item);

    boolean remove(String code);

    List<FallbackPurchaseCardTier> list();
}
