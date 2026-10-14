package com.acme.finance.spendctl.purchasecard.budget;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card groups by code. */
public interface PurchaseCardGroupStore {
    Optional<PurchaseCardGroup> find(String code);

    void save(PurchaseCardGroup item);

    boolean remove(String code);

    List<PurchaseCardGroup> list();
}
