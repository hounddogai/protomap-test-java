package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.List;
import java.util.Optional;

/** Keeps weighted purchase card tiers by code. */
public interface WeightedPurchaseCardTierStore {
    Optional<WeightedPurchaseCardTier> find(String code);

    void save(WeightedPurchaseCardTier item);

    boolean remove(String code);

    List<WeightedPurchaseCardTier> list();
}
