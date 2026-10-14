package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.List;
import java.util.Optional;

/** Keeps tiered purchase card scores by code. */
public interface TieredPurchaseCardScoreStore {
    Optional<TieredPurchaseCardScore> find(String code);

    void save(TieredPurchaseCardScore item);

    boolean remove(String code);

    List<TieredPurchaseCardScore> list();
}
