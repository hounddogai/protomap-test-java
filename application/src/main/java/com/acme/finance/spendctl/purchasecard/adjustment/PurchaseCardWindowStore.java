package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card windows by code. */
public interface PurchaseCardWindowStore {
    Optional<PurchaseCardWindow> find(String code);

    void save(PurchaseCardWindow item);

    boolean remove(String code);

    List<PurchaseCardWindow> list();
}
