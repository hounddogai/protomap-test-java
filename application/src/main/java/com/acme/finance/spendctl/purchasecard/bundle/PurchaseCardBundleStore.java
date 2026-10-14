package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.List;
import java.util.Optional;

/** Keeps purchase card bundles by code. */
public interface PurchaseCardBundleStore {
    Optional<PurchaseCardBundle> find(String code);

    void save(PurchaseCardBundle item);

    boolean remove(String code);

    List<PurchaseCardBundle> list();
}
