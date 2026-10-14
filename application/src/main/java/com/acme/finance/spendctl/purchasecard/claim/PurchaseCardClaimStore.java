package com.acme.finance.spendctl.purchasecard.claim;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card claims by code. */
public interface PurchaseCardClaimStore {
    Optional<PurchaseCardClaim> find(String code);

    void save(PurchaseCardClaim item);

    boolean remove(String code);

    List<PurchaseCardClaim> list();
}
