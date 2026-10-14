package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card slots by code. */
public interface PurchaseCardSlotStore {
    Optional<PurchaseCardSlot> find(String code);

    void save(PurchaseCardSlot item);

    boolean remove(String code);

    List<PurchaseCardSlot> list();
}
