package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card targets by code. */
public interface PurchaseCardTargetStore {
    Optional<PurchaseCardTarget> find(String code);

    void save(PurchaseCardTarget item);

    boolean remove(String code);

    List<PurchaseCardTarget> list();
}
