package com.acme.finance.spendctl.purchasecard.policy;

import java.util.List;
import java.util.Optional;

/** Keeps pending purchase card policies by code. */
public interface PendingPurchaseCardPolicyStore {
    Optional<PendingPurchaseCardPolicy> find(String code);

    void save(PendingPurchaseCardPolicy item);

    boolean remove(String code);

    List<PendingPurchaseCardPolicy> list();
}
