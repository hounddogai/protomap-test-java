package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card policies by code. */
public interface PurchaseCardPolicyStore {
    Optional<PurchaseCardPolicy> find(String code);

    void save(PurchaseCardPolicy item);

    boolean remove(String code);

    List<PurchaseCardPolicy> list();
}
