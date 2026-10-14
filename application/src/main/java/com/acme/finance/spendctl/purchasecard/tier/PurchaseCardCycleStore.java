package com.acme.finance.spendctl.purchasecard.tier;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card cycles by code. */
public interface PurchaseCardCycleStore {
    Optional<PurchaseCardCycle> find(String code);

    void save(PurchaseCardCycle item);

    boolean remove(String code);

    List<PurchaseCardCycle> list();
}
