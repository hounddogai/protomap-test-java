package com.acme.finance.spendctl.purchasecard.profile;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card baselines by code. */
public interface PurchaseCardBaselineStore {
    Optional<PurchaseCardBaseline> find(String code);

    void save(PurchaseCardBaseline item);

    boolean remove(String code);

    List<PurchaseCardBaseline> list();
}
