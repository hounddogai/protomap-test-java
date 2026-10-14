package com.acme.finance.spendctl.purchasecard.policy;

import java.util.List;
import java.util.Optional;

/** Keeps manual purchase card slots by code. */
public interface ManualPurchaseCardSlotStore {
    Optional<ManualPurchaseCardSlot> find(String code);

    void save(ManualPurchaseCardSlot item);

    boolean remove(String code);

    List<ManualPurchaseCardSlot> list();
}
