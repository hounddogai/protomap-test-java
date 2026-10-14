package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.List;
import java.util.Optional;

/** Keeps fallback purchase card policies by code. */
public interface FallbackPurchaseCardPolicyStore {
    Optional<FallbackPurchaseCardPolicy> find(String code);

    void save(FallbackPurchaseCardPolicy item);

    boolean remove(String code);

    List<FallbackPurchaseCardPolicy> list();
}
