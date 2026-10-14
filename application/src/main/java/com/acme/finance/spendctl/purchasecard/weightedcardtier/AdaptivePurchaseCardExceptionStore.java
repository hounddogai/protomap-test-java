package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.List;
import java.util.Optional;

/** Keeps adaptive purchase card exceptions by code. */
public interface AdaptivePurchaseCardExceptionStore {
    Optional<AdaptivePurchaseCardException> find(String code);

    void save(AdaptivePurchaseCardException item);

    boolean remove(String code);

    List<AdaptivePurchaseCardException> list();
}
