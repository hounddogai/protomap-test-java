package com.acme.finance.spendctl.purchasecard.policy;

import java.util.List;
import java.util.Optional;

/** Keeps tiered purchase card exceptions by code. */
public interface TieredPurchaseCardExceptionStore {
    Optional<TieredPurchaseCardException> find(String code);

    void save(TieredPurchaseCardException item);

    boolean remove(String code);

    List<TieredPurchaseCardException> list();
}
